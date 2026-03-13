package com.mycart.order_inventory_service.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateOrderItemRequest {

    @NotNull
    private Long productId;

    @Min(1)
    private Integer qty;

    public @NotNull Long getProductId() {
        return productId;
    }

    public void setProductId(@NotNull Long productId) {
        this.productId = productId;
    }

    public @Min(1) Integer getQty() {
        return qty;
    }

    public void setQty(@Min(1) Integer qty) {
        this.qty = qty;
    }
}
