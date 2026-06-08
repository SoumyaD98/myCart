package com.mycart.product_service.inventory.service;

import com.mycart.product_service.inventory.model.Inventory;

public interface InventoryService {
    Inventory setStock(Long productId,Integer qty);
    Inventory getStock(Long productId);
}
