package org.example.patterns.patterns.factory;

import org.example.patterns.model.PaymentType;

public class PaymentServiceFactory {

    public PaymentService createPaymentService(PaymentType type) {
        return switch (type) {
            case CARD -> new CardPaymentService();
            case CASH -> new CashPaymentService();
        };
    }
}