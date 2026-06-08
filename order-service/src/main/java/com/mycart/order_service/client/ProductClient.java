package com.mycart.order_service.client;


import com.mycart.order_service.order.dto.InventoryResponse;
import com.mycart.order_service.order.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/inventory/{productId}/stock")
    InventoryResponse getStock(@PathVariable Long productId);

    @PutMapping("/inventory/admin/{productId}/stock")
    void setStock(@PathVariable Long productId, @RequestParam Integer qty);

    @GetMapping("/products/{id}")
    ProductResponse getProduct(@PathVariable Long id);
}
