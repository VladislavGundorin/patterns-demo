package org.example.patterns.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private Long id;
    private List<OrderItem> items;
    private double totalPrice;
    private OrderStatus status;

    private Order() {
    }

    public Long getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public static class OrderBuilder {
        private Long id;
        private List<OrderItem> items = new ArrayList<>();
        private double totalPrice;
        private OrderStatus status = OrderStatus.NEW;

        public OrderBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public OrderBuilder addItem(OrderItem item) {
            this.items.add(item);
            this.totalPrice += item.getTotalPrice();
            return this;
        }

        public OrderBuilder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public Order build() {
            Order order = new Order();
            order.id = this.id;
            order.items = this.items;
            order.totalPrice = this.totalPrice;
            order.status = this.status;
            return order;
        }
    }
}
