package com.mycart.product_service.product.controller;

import com.mycart.product_service.product.dto.ProductResponse;
import com.mycart.product_service.product.model.Product;
import com.mycart.product_service.product.service.ProductService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final  ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public Page<ProductResponse> getAll(Pageable pageable){
        return productService.getProducts(pageable);
    }

    //ADMIN
    @PostMapping("/admin/createProduct")
    public Product create(
            @RequestHeader("X-User") String user,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody Product product){


        return productService.create(product);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@Valid @PathVariable Long id){
        return productService.getProductById(id);
    }
}
