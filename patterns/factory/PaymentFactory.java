package patterns.factory;

import service.PaymentService;

public class PaymentFactory {
    public static PaymentService getPaymentService(String type) {
        if ("CREDIT_CARD".equalsIgnoreCase(type)) {
            return new CreditCardPayment();
        } else if ("UPI".equalsIgnoreCase(type)) {
            return new UpiPayment();
        }
        throw new IllegalArgumentException("Unknown payment type: " + type);
    }
}
