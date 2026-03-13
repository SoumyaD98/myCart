package com.mycart.order_inventory_service.product.repository;

import com.mycart.order_inventory_service.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
