package patterns.factory;

import model.Booking;
import service.PaymentService;

public class CreditCardPayment implements PaymentService {
    @Override
    public boolean processPayment(Booking booking, String idempotencyKey) {
        System.out.println("Processing Credit Card payment for booking " + booking.getBookingId() + " with key: " + idempotencyKey);
        return true; // Simulate success
    }
}
