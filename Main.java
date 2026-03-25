import model.*;
import enums.*;
import service.*;
import util.SeatLockProvider;
import patterns.singleton.BookingManager;
import patterns.observer.*;
import patterns.strategy.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== MOVIE TICKET BOOKING SYSTEM SIMULATION ===\n");

        // 1. Initializing Services
        SeatLockProvider lockProvider = new SeatLockProvider(5); // 5 min lock
        PricingService pricingService = new NormalPricingStrategy(); // Strategy Pattern
        BookingService bookingService = new BookingService(lockProvider, pricingService);
        WaitlistService waitlistService = new WaitlistService();
        BookingExpiryManager expiryManager = new BookingExpiryManager(lockProvider);
        expiryManager.start();

        // 2. Setting up Observers (Observer Pattern)
        BookingManager.getInstance().getNotificationService().addObserver(new EmailNotification());
        BookingManager.getInstance().getNotificationService().addObserver(new SmsNotification());

        // 3. Seeding Data
        Movie movie = new Movie("M1", "Inception", 148, "Sci-Fi");
        Theatre theatre = new Theatre("T1", "PVR Cinemas", "Mumbai");
        Screen screen = new Screen("S1", theatre);
        theatre.addScreen(screen);

        List<ShowSeat> showSeats = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            Seat seat = new Seat("SEAT-" + i, "A", i, SeatType.REGULAR);
            screen.addSeat(seat);
            showSeats.add(new ShowSeat("SS-" + i, seat, null, 250.0));
        }

        Show show = new Show("SHOW-1", movie, screen, LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(5));
        
        // 4. Users
        User user1 = new User("U1", "Alice", "alice@example.com");
        User user2 = new User("U2", "Bob", "bob@example.com");

        // 5. Scenario 1: Concurrent Booking Attempt
        System.out.println("SCENARIO 1: Alice and Bob try to book the same seats concurrently.");
        List<ShowSeat> seatsToBook = Arrays.asList(showSeats.get(0), showSeats.get(1)); // Seat 1, 2

        ExecutorService executor = Executors.newFixedThreadPool(2);
        
        Callable<String> aliceTask = () -> {
            try {
                Booking booking = bookingService.createBooking(user1, show, seatsToBook);
                return "Alice Success: " + booking.getBookingId();
            } catch (Exception e) {
                return "Alice failed: " + e.getMessage();
            }
        };

        Callable<String> bobTask = () -> {
            try {
                Booking booking = bookingService.createBooking(user2, show, seatsToBook);
                return "Bob Success: " + booking.getBookingId();
            } catch (Exception e) {
                 waitlistService.addToWaitlist(user2, show);
                 return "Bob failed and added to waitlist: " + e.getMessage();
            }
        };

        List<Future<String>> results = executor.invokeAll(Arrays.asList(aliceTask, bobTask));
        for (Future<String> res : results) {
            System.out.println(res.get());
        }

        // 6. Scenario 2: Confirming Alice's Booking with Idempotency
        System.out.println("\nSCENARIO 2: Alice confirms her booking.");
        String aliceBookingId = null;
        for (Future<String> res : results) {
            String s = res.get();
            if (s.contains("Alice Success")) aliceBookingId = s.split(": ")[1];
        }

        if (aliceBookingId != null) {
            String idKey = "IDEM-123";
            bookingService.confirmBooking(aliceBookingId, idKey);
            System.out.println("Retrying confirmation with same key (Idempotency test)...");
            bookingService.confirmBooking(aliceBookingId, idKey);
        }

        // 7. Scenario 3: Waitlist Notification
        System.out.println("\nSCENARIO 3: Alice cancels her booking, notify waitlist.");
        if (aliceBookingId != null) {
            bookingService.cancelBooking(aliceBookingId);
            User nextUser = waitlistService.notifyNextUser(show);
            if (nextUser != null) {
                System.out.println("Notification sent to " + nextUser.getName() + " that seats are available.");
            }
        }

        // 8. Scenario 4: Lock Expiration Simulation
        System.out.println("\nSCENARIO 4: Simulate lock expiration.");
        List<ShowSeat> seat3 = Arrays.asList(showSeats.get(2)); // Seat 3
        bookingService.createBooking(user1, show, seat3);
        System.out.println("Seat 3 locked by Alice. Status: " + showSeats.get(2).getStatus());
        
        System.out.println("Wait for lock expiration simulation (triggering manually)...");
        lockProvider.autoExpireLocks(); // Manually triggering for test (normally handled by coordinator)
        
        System.out.println("Seat 3 is now: " + showSeats.get(2).getStatus());

        // Cleanup
        executor.shutdown();
        expiryManager.stop();
        System.out.println("\n=== SIMULATION COMPLETE ===");
    }
}
