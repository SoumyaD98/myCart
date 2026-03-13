package com.mycart.order_inventory_service.order.service.impl;

import com.mycart.order_inventory_service.inventory.model.Inventory;
import com.mycart.order_inventory_service.inventory.repository.InventoryRepository;
import com.mycart.order_inventory_service.order.dto.CreateOrderItemRequest;
import com.mycart.order_inventory_service.order.dto.CreateOrderRequest;
import com.mycart.order_inventory_service.order.dto.OrderItemResponse;
import com.mycart.order_inventory_service.order.dto.OrderResponse;
import com.mycart.order_inventory_service.order.enums.OrderStatus;
import com.mycart.order_inventory_service.order.model.Order;
import com.mycart.order_inventory_service.order.model.OrderItem;
import com.mycart.order_inventory_service.order.repository.OrderRepository;
import com.mycart.order_inventory_service.order.service.OrderService;
import com.mycart.order_inventory_service.order.util.OrderCalculator;
import com.mycart.order_inventory_service.product.model.Product;
import com.mycart.order_inventory_service.product.repository.ProductRepository;
import com.mycart.order_inventory_service.user.model.User;
import com.mycart.order_inventory_service.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository, ProductRepository productRepository, InventoryRepository inventoryRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(String userEmail, CreateOrderRequest request) {
        //Get the user using user Email Id
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(()-> new EntityNotFoundException("User not found: "+
                        userEmail));

        //Validate Stock
        for(CreateOrderItemRequest itemRequest:request.getItems()){
            Inventory inv = inventoryRepository.findByProductId((itemRequest.getProductId()))
                    .orElseThrow(()-> new EntityNotFoundException("Inventory not found for ProductId: " +
                            itemRequest.getProductId()));
            if(inv.getAvailableQty()<itemRequest.getQty()){
                throw new IllegalArgumentException("Insufficient stock for product "+
                        itemRequest.getProductId()+"; Available= "+inv.getAvailableQty()
                +" Requested= "+itemRequest.getQty());
            }
        }

        //Create Order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CREATED);

        //Create items + reduce stock
        for(CreateOrderItemRequest itemRequest: request.getItems()){
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(()-> new EntityNotFoundException(
                            "Product not found: "+itemRequest.getProductId()));
            Inventory inv = inventoryRepository.findByProductId((itemRequest.getProductId()))
                    .orElseThrow(()-> new EntityNotFoundException("Inventory not found for ProductId: " +
                            itemRequest.getProductId()));
            inv.setAvailableQty(inv.getAvailableQty()- itemRequest.getQty());
            inventoryRepository.save(inv);
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQty(itemRequest.getQty());
            item.setPriceAtPurchase(product.getPrice());
            order.getItems().add(item);
        }
        Order savedOrder= orderRepository.save(order);
        return toOrderResponseDTO(savedOrder);
    }

    private OrderResponse toOrderResponseDTO(Order savedOrder) {
        OrderResponse responseDto= new OrderResponse();
        responseDto.setId(savedOrder.getId());
        responseDto.setStatus(savedOrder.getStatus());
        responseDto.setCreatedAt(savedOrder.getCreatedAt());

        List<OrderItemResponse> itemList = savedOrder.getItems().stream()
                .map(item->{
                    OrderItemResponse itemResponse = new OrderItemResponse();
                    itemResponse.setProductId(item.getProduct().getId());
                    itemResponse.setProductName(item.getProduct().getName());
                    itemResponse.setQty(item.getQty());
                    itemResponse.setPriceAtPurchase(item.getPriceAtPurchase());
                    return itemResponse;
                }).toList();
        responseDto.setItems(itemList);

        Double total = OrderCalculator.calculateTotalAmount(savedOrder.getItems());
        responseDto.setTotalAmount(total);
        return  responseDto;
    }

    @Override
    @Transactional
    public Page<OrderResponse> getMyOrders(String userEmail, Pageable pageable) {
//        return orderRepository.findByUserEmailOrderByCreatedAtDesc(userEmail)
//                .stream()
//                .map(this::toOrderResponseDTO)
//                .collect(Collectors.toList());
        return orderRepository.findByUserEmailOrderByCreatedAtDesc(userEmail,pageable)
                .map(this::toOrderResponseDTO);
    }

    @Override
    @Transactional
    public OrderResponse getMyOrderById(String userEmail, Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new EntityNotFoundException("Order not found: "
                +orderId));
        if(!order.getUser().getEmail().equals(userEmail)){
            throw new IllegalArgumentException("Access denied for order: "
            +orderId);
        }
        return toOrderResponseDTO(order);
    }

    @Override
    @Transactional
    public OrderResponse cancelMyOrder(String userEmail, Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->
                        new EntityNotFoundException("Order not found: "+
                                orderId));
        if(!order.getUser().getEmail().equals(userEmail)){
            throw new IllegalArgumentException("Access denied for order: "
            +orderId);
        }
        for(OrderItem item:order.getItems()){
            Inventory inv = inventoryRepository.findByProductId(item.getProduct().getId())
                    .orElseThrow(()-> new EntityNotFoundException("Inventory not found for Product: "
                    +item.getProduct().getId()));
            inv.setAvailableQty(inv.getAvailableQty()+item.getQty());
            inventoryRepository.save(inv);
        }
        order.setStatus(OrderStatus.CANCELLED);
        Order savedOrder = orderRepository.save(order);
        return toOrderResponseDTO(savedOrder);
    }
}
