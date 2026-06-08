package com.mycart.product_service.product.service.impl;

//import com.mycart.product_service.order.repository.OrderItemRepository;
import com.mycart.product_service.product.dto.ProductResponse;
import com.mycart.product_service.product.model.Product;
import com.mycart.product_service.product.repository.ProductRepository;
import com.mycart.product_service.product.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository
    ) {

        this.productRepository = productRepository;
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
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException(
                        "Product not found for Product id: "+id
                ));
        ProductResponse productResponse = new ProductResponse();
        productResponse.setActive(product.isActive());
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setPrice(product.getPrice());
        return productResponse;
    }

//    @Override
//    public List<TopProductResponse> getTopSellingProducts(Integer limit) {
//        //Restriction can be done on UI also
//       return orderItemRepository.findTopSellingProduct(PageRequest.of(0,Math.min(limit,10)));
//    }
}
