package org.example.patterns.dto;

import java.util.List;

public class OrderRequestDto {

    private List<OrderItemRequestDto> items;
    private String paymentType;

    public OrderRequestDto() {
    }

    public List<OrderItemRequestDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequestDto> items) {
        this.items = items;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
}