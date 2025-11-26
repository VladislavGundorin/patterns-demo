package org.example.patterns.patterns.factory;

import org.example.patterns.model.Order;
import org.example.patterns.patterns.Singleton.AppLogger;

public class CardPaymentService implements PaymentService {
    @Override
    public void pay(Order order) {
        AppLogger.getInstance().log(
                "Оплата заказа #" + order.getId() + " банковской картой. Сумма: " + order.getTotalPrice()
        );
    }
}