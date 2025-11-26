package org.example.patterns.dto;

public class OrderShortDto {
    private Long id;
    private double totalPrice;
    private String status;

    public OrderShortDto() {
    }

    public OrderShortDto(Long id, double totalPrice, String status) {
        this.id = id;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
