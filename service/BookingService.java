package service;

import model.*;
import enums.*;
import util.SeatLockProvider;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import patterns.singleton.BookingManager;

public class BookingService {
    private final SeatLockProvider lockProvider;
    private final PricingService pricingService;
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();
    private final Set<String> processedPayments = Collections.newSetFromMap(new ConcurrentHashMap<>());

    public BookingService(SeatLockProvider lockProvider, PricingService pricingService) {
        this.lockProvider = lockProvider;
        this.pricingService = pricingService;
    }

    public Booking createBooking(User user, Show show, List<ShowSeat> seats) throws Exception {
        if (!lockProvider.lockSeats(seats, user)) {
            throw new Exception("Seats are already locked or booked.");
        }

        double totalPrice = pricingService.calculatePrice(seats);
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, user, show, seats, totalPrice);
        bookings.put(bookingId, booking);

        BookingManager.getInstance().getAuditService().logAction("CREATE_BOOKING", user.getUserId(), 
            "Booking ID: " + bookingId + ", Seats: " + seats.size());

        return booking;
    }

    public synchronized void confirmBooking(String bookingId, String idempotencyKey) throws Exception {
        Booking booking = bookings.get(bookingId);
        if (booking == null) throw new Exception("Booking not found.");

        if (processedPayments.contains(idempotencyKey)) {
            System.out.println("Idempotency hit: Payment already processed for key " + idempotencyKey);
            return;
        }

        // Validate locks
        for (ShowSeat seat : booking.getSeats()) {
            lockProvider.validateLock(seat, booking.getUser());
        }

        // Process payment simulation
        booking.setStatus(BookingStatus.CONFIRMED);
        for (ShowSeat seat : booking.getSeats()) {
            seat.book();
        }
        processedPayments.add(idempotencyKey);

        BookingManager.getInstance().getAuditService().logAction("CONFIRM_BOOKING", booking.getUser().getUserId(), 
            "Booking ID: " + bookingId);
        BookingManager.getInstance().getNotificationService().notifyObservers(booking);
    }

    public synchronized void cancelBooking(String bookingId) throws Exception {
        Booking booking = bookings.get(bookingId);
        if (booking == null) throw new Exception("Booking not found.");

        booking.setStatus(BookingStatus.CANCELLED);
        lockProvider.unlockSeats(booking.getSeats());

        BookingManager.getInstance().getAuditService().logAction("CANCEL_BOOKING", booking.getUser().getUserId(), 
            "Booking ID: " + bookingId);
        BookingManager.getInstance().getNotificationService().notifyObservers(booking);
    }
}
