package com.example.OrderService.response;

public class OrderResponse {

    private int orderId;
    private int quantity;
    private ProductResponse productDetails;

    // Constructors
    public OrderResponse() {
    }

    public OrderResponse(int orderId, int quantity, ProductResponse productDetails) {
        this.orderId = orderId;
        this.quantity = quantity;
        this.productDetails = productDetails;
    }

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ProductResponse getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(ProductResponse productDetails) {
        this.productDetails = productDetails;
    }
}