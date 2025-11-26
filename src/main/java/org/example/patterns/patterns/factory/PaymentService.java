package org.example.patterns.patterns.factory;

import org.example.patterns.model.Order;

public interface PaymentService {
    void pay(Order order);
}