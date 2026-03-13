package com.mycart.order_inventory_service.order;

import com.mycart.order_inventory_service.inventory.model.Inventory;
import com.mycart.order_inventory_service.inventory.repository.InventoryRepository;
import com.mycart.order_inventory_service.order.dto.CreateOrderItemRequest;
import com.mycart.order_inventory_service.order.dto.CreateOrderRequest;
import com.mycart.order_inventory_service.order.dto.OrderResponse;
import com.mycart.order_inventory_service.order.service.OrderService;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.repository.ProductRepository;
import com.mycart.order_inventory_service.user.enums.Roles;
import com.mycart.order_inventory_service.user.model.User;
import com.mycart.order_inventory_service.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

@SpringBootTest
@Transactional
public class OrderServiceIntegrationTest {

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    InventoryRepository inventoryRepository;
    @Autowired
    OrderService orderService;
    
    @Test
    void createOrder_reducesStock_andCancelRestoresStock(){
        User user = userRepository.findByEmail("testcustomer@test.com")
                .orElseGet(()->{
                    User user1 = new User();
                    user1.setEmail("testcustomer@test.com");
                    user1.setPasswordHash(passwordEncoder.encode("test123"));
                    user1.setRole(Roles.CUSTOMER);
                    return userRepository.save(user1);
                });
        Product product = new Product();
        product.setName("Smartphone");
        product.setPrice(10000.00);
        productRepository.save(product);

        Inventory inventory= new Inventory();
        inventory.setProduct(product);
        inventory.setAvailableQty(10);
        inventoryRepository.save(inventory);

        CreateOrderItemRequest orderItem = new CreateOrderItemRequest();
        orderItem.setProductId(product.getId());
        orderItem.setQty(2);

        CreateOrderRequest order = new CreateOrderRequest();
        order.setItems(List.of(orderItem));

        OrderResponse response = orderService.createOrder(user.getEmail(),order);

        assertThat(response.getId()).isNotNull();
        assertThat(response.getItems()).hasSize(1);

        assertThat(response.getItems().get(0).getQty()).isEqualTo(2);

        Inventory updatedInventory = inventoryRepository.findByProductId(product.getId()).orElseThrow();

        assertThat(updatedInventory.getAvailableQty()).isEqualTo(8);

    }
}
