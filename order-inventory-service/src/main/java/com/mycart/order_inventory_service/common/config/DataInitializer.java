package com.mycart.order_inventory_service.common.config;

import com.mycart.order_inventory_service.inventory.model.Inventory;
import com.mycart.order_inventory_service.inventory.repository.InventoryRepository;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.repository.ProductRepository;
import com.mycart.order_inventory_service.user.enums.Roles;
import com.mycart.order_inventory_service.user.model.User;
import com.mycart.order_inventory_service.user.repository.UserRepository;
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
    CommandLineRunner initUsers(UserRepository userRepository,
                                ProductRepository productRepository,
                                InventoryRepository inventoryRepository,
                                PasswordEncoder passwordEncoder){
        return args -> {
            if(!userRepository.existsByEmail("admin@test.com")){
                User admin = new User();
                admin.setEmail("admin@test.com");
                admin.setPasswordHash(passwordEncoder.encode("admin123"));
                admin.setRole(Roles.ADMIN);
                userRepository.save(admin);
            }
            if(!userRepository.existsByEmail("customer@test.com")){
                User customer = new User();
                customer.setEmail("customer@test.com");
                customer.setPasswordHash(passwordEncoder.encode("cust123"));
                customer.setRole(Roles.CUSTOMER);
                userRepository.save(customer);

            }
            if(!userRepository.existsByEmail("customer2@test.com")){
                User customer = new User();
                customer.setEmail("customer2@test.com");
                customer.setPasswordHash(passwordEncoder.encode("cust123"));
                customer.setRole(Roles.CUSTOMER);
                userRepository.save(customer);

            }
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
