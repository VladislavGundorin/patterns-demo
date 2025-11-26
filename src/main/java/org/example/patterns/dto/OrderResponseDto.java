package org.example.patterns.dto;

public class OrderResponseDto {

    private Long orderId;
    private double totalPrice;
    private String status;

    public OrderResponseDto() {
    }

    public OrderResponseDto(Long orderId, double totalPrice, String status) {
        this.orderId = orderId;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}