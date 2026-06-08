package com.mycart.order_service.order.dto;

public class TopProductResponse {
    private Long productId;
    private String productName;
    private Long quantity;

    public TopProductResponse(Long productId, String productName, Long quantity) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
    }

    public TopProductResponse(Long productId, Long quantity) {
        this.productId = productId;
        this.productName = "";
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }
}
