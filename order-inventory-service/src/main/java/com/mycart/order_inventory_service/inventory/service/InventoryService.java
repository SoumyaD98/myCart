package com.mycart.order_inventory_service.inventory.service;

import com.mycart.order_inventory_service.inventory.model.Inventory;

public interface InventoryService {
    Inventory setStock(Long productId,Integer qty);
    Inventory getStock(Long productId);
}
