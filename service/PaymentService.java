package service;

import model.Booking;

public interface PaymentService {
    boolean processPayment(Booking booking, String idempotencyKey);
}
