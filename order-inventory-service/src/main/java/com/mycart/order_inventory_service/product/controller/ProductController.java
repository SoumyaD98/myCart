package com.mycart.order_inventory_service.product.controller;

import com.mycart.order_inventory_service.product.dto.ProductResponse;
import com.mycart.order_inventory_service.product.dto.TopProductResponse;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.service.ProductService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ProductController {
    private final  ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    //PUBLIC
//    @GetMapping("/products")
//    public List<Product> getAll(){
//        return productService.findAll();
//    }

    @GetMapping("/products")
    public Page<ProductResponse> getAll(Pageable pageable){
        return productService.getProducts(pageable);
    }

    //ADMIN
    @SecurityRequirement(name = "basicAuth")
    @PostMapping("/admin/createProduct")
    public Product create(@Valid @RequestBody Product product){
        return productService.create(product);
    }

    @GetMapping("/products/top")
    public List<TopProductResponse> getTopSellingProducts(@RequestParam(defaultValue = "5") Integer limit){
       return productService.getTopSellingProducts(limit);
    }
}
