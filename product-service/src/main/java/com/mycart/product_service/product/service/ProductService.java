package com.mycart.product_service.product.service;

import com.mycart.product_service.product.dto.ProductResponse;
import com.mycart.product_service.product.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    Product create(Product product);
    List<Product> findAll();
    Page<ProductResponse> getProducts(Pageable pageable);

    ProductResponse getProductById(Long id);
//    List<TopProductResponse> getTopSellingProducts(Integer limit);
}
