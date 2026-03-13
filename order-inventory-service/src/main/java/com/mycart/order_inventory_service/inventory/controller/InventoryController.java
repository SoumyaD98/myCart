package com.mycart.order_inventory_service.inventory.controller;

import com.mycart.order_inventory_service.inventory.model.Inventory;
import com.mycart.order_inventory_service.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/products/{productId}/stock")
    public Inventory getStock(@PathVariable Long productId){
        return inventoryService.getStock(productId);
    }

    @SecurityRequirement(name = "basicAuth")
    @PutMapping("/admin/products/{productId}/stock")
    public Inventory setStock(@PathVariable Long productId,
                              @RequestParam @Min(0) Integer qty){
        return inventoryService.setStock(productId,qty);
    }
}
