package com.mycart.order_inventory_service.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class CreateOrderRequest {

    @Valid
    @NotEmpty
    private List<CreateOrderItemRequest> items;

    public @Valid @NotEmpty List<CreateOrderItemRequest> getItems() {
        return items;
    }

    public void setItems(@Valid @NotEmpty List<CreateOrderItemRequest> items) {
        this.items = items;
    }
}
