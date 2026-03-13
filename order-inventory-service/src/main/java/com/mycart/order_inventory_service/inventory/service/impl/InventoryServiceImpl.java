package com.mycart.order_inventory_service.inventory.service.impl;

import com.mycart.order_inventory_service.inventory.model.Inventory;
import com.mycart.order_inventory_service.inventory.repository.InventoryRepository;
import com.mycart.order_inventory_service.inventory.service.InventoryService;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public Inventory setStock(Long productId, Integer qty) {
        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new EntityNotFoundException("Product not found: "+productId));
        Inventory inv = inventoryRepository.findByProductId(productId)
                .orElseGet(()->{
                    Inventory i = new Inventory();
                    i.setProduct(product);
                    return i;
                });
        inv.setAvailableQty(qty);
        return inventoryRepository.save(inv);
    }

    @Override
    public Inventory getStock(Long productId) {
        return inventoryRepository.findByProductId(productId)
                .orElseThrow(()->new EntityNotFoundException(
                        "Inventory not found for Product id: "+productId
                ));
    }
}
