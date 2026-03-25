package patterns.observer;

import model.Booking;

public class SmsNotification implements BookingObserver {
    @Override
    public void onBookingStatusChange(Booking booking) {
        System.out.println("Sending SMS notification to " + booking.getUser().getName() + 
                           ": Booking " + booking.getBookingId() + " status is " + booking.getStatus());
    }
}
