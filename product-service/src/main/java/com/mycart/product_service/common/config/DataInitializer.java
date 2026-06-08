package com.mycart.product_service.common.config;

import com.mycart.product_service.inventory.model.Inventory;
import com.mycart.product_service.inventory.repository.InventoryRepository;
import com.mycart.product_service.product.model.Product;
import com.mycart.product_service.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Profile("dev")
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(ProductRepository productRepository,
                                InventoryRepository inventoryRepository,
                                PasswordEncoder passwordEncoder){
        return args -> {
            if(productRepository.count()==0){
                String[] phoneNames = {
                        "Samsung Galaxy S24",
                        "iPhone 15 Pro",
                        "Google Pixel 8",
                        "OnePlus 12",
                        "Xiaomi Mi 14",
                        "Sony Xperia 1 V",
                        "Motorola Edge 40",
                        "Nothing Phone 2"
                };

                Double[] phonePricesInINR = {
                        69999.0,
                        129900.0,
                        65999.0,
                        69999.0,
                        49999.0,
                        89999.0,
                        29999.0,
                        38999.0
                };
                List<Product> products = new ArrayList<>();
                List<Inventory> inventories = new ArrayList<>();
                for(int i=0;i<phoneNames.length;i++){
                    Product product = new Product();
                    product.setName(phoneNames[i]);
                    product.setPrice(phonePricesInINR[i]);
                    products.add(product);

                    Inventory inventory = new Inventory();
                    inventory.setProduct(product);
                    inventory.setAvailableQty(10);
                    inventories.add(inventory);
                }
                productRepository.saveAll(products);
                inventoryRepository.saveAll(inventories);
            }
        };
    }
}
