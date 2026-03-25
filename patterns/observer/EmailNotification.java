package patterns.observer;

import model.Booking;

public class EmailNotification implements BookingObserver {
    @Override
    public void onBookingStatusChange(Booking booking) {
        System.out.println("Sending EMAIL notification to " + booking.getUser().getEmail() + 
                           ": Booking " + booking.getBookingId() + " is now " + booking.getStatus());
    }
}
