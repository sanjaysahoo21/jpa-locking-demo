package com.example.jpalocking.dto;

public class OrderResponse {
    private String orderId;
    private Long productId;
    private int quantity;
    private int remainingStock;

    public OrderResponse() {
    }

    public OrderResponse(String orderId, Long productId, int quantity, int remainingStock) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.remainingStock = remainingStock;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getRemainingStock() {
        return remainingStock;
    }

    public void setRemainingStock(int remainingStock) {
        this.remainingStock = remainingStock;
    }
}
