package com.mycart.order_inventory_service.product.service.impl;

import com.mycart.order_inventory_service.order.repository.OrderItemRepository;
import com.mycart.order_inventory_service.product.dto.ProductResponse;
import com.mycart.order_inventory_service.product.dto.TopProductResponse;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.repository.ProductRepository;
import com.mycart.order_inventory_service.product.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public ProductServiceImpl(ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public Product create(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Page<ProductResponse> getProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(p->{
            ProductResponse productResponse = new ProductResponse();
            productResponse.setName(p.getName());
            productResponse.setId(p.getId());
            productResponse.setActive(p.isActive());
            productResponse.setPrice(p.getPrice());
            return productResponse;
        });
    }

    @Override
    public List<TopProductResponse> getTopSellingProducts(Integer limit) {
        //Restriction can be done on UI also
       return orderItemRepository.findTopSellingProduct(PageRequest.of(0,Math.min(limit,10)));
    }
}
