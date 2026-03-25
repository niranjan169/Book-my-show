package patterns.observer;

import model.Booking;

public class NotificationService {
    private final java.util.List<BookingObserver> observers = new java.util.ArrayList<>();

    public void addObserver(BookingObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(Booking booking) {
        for (BookingObserver observer : observers) {
            observer.onBookingStatusChange(booking);
        }
    }
}
