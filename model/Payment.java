package model;

import enums.PaymentStatus;

public class Payment {
    private final String paymentId;
    private final Booking booking;
    private PaymentStatus status;
    private final String idempotencyKey;

    public Payment(String paymentId, Booking booking, String idempotencyKey) {
        this.paymentId = paymentId;
        this.booking = booking;
        this.status = PaymentStatus.PENDING;
        this.idempotencyKey = idempotencyKey;
    }

    public String getPaymentId() { return paymentId; }
    public Booking getBooking() { return booking; }
    public PaymentStatus getStatus() { return status; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public synchronized void setStatus(PaymentStatus status) { this.status = status; }
}
