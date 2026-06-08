package com.mycart.product_service.inventory.controller;

import com.mycart.product_service.inventory.model.Inventory;
import com.mycart.product_service.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}/stock")
    public Inventory getStock(@PathVariable Long productId){
        return inventoryService.getStock(productId);
    }


    @PutMapping("/admin/{productId}/stock")
    public Inventory setStock(@PathVariable Long productId,
                              @RequestParam @Min(0) Integer qty){
        return inventoryService.setStock(productId,qty);
    }
}
