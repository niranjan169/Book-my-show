package patterns.observer;

import model.Booking;

public interface BookingObserver {
    void onBookingStatusChange(Booking booking);
}
