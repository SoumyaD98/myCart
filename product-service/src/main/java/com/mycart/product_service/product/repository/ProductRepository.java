package com.mycart.product_service.product.repository;

import com.mycart.product_service.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
