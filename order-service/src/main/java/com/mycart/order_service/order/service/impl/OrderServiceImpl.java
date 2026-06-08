package com.mycart.order_service.order.service.impl;


import com.mycart.order_service.client.ProductClient;
import com.mycart.order_service.order.dto.*;
import com.mycart.order_service.order.enums.OrderStatus;
import com.mycart.order_service.order.model.Order;
import com.mycart.order_service.order.model.OrderItem;
import com.mycart.order_service.order.repository.OrderItemRepository;
import com.mycart.order_service.order.repository.OrderRepository;
import com.mycart.order_service.order.service.OrderService;
import com.mycart.order_service.order.util.OrderCalculator;
import com.mycart.order_service.user.model.User;
import com.mycart.order_service.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductClient productClient;
    private final OrderItemRepository orderItemRepository;


    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository, ProductClient productClient,
                            OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productClient = productClient;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(String userEmail, CreateOrderRequest request) {
        //Get the user using user Email Id
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(()-> new EntityNotFoundException("User not found: "+
                        userEmail));

        //Create Order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CREATED);
        //Create items + reduce stock
        for(CreateOrderItemRequest itemRequest: request.getItems()) {
            ProductResponse productResponse =
                    productClient.getProduct(itemRequest.getProductId());
            InventoryResponse inventoryResponse =
                    productClient.getStock(itemRequest.getProductId());
            if (inventoryResponse.getAvailableQty() < itemRequest.getQty()) {
                throw new IllegalArgumentException("Insufficient stock for product " +
                        itemRequest.getProductId() + "; Available= " + inventoryResponse.getAvailableQty()
                        + " Requested= " + itemRequest.getQty());
            }
            productClient.setStock(itemRequest.getProductId(), inventoryResponse.getAvailableQty() - itemRequest.getQty());
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProductId(productResponse.getId());
            item.setQty(itemRequest.getQty());
            item.setPriceAtPurchase(productResponse.getPrice());
            order.getItems().add(item);
        }
        Order savedOrder = orderRepository.save(order);
        return toOrderResponseDTO(savedOrder);
    }

    private OrderResponse toOrderResponseDTO(Order savedOrder) {
        OrderResponse responseDto= new OrderResponse();
        responseDto.setId(savedOrder.getId());
        responseDto.setStatus(savedOrder.getStatus());
        responseDto.setCreatedAt(savedOrder.getCreatedAt());

        List<OrderItemResponse> itemList = savedOrder.getItems().stream()
                .map(item->{
                    ProductResponse productResponse =
                            productClient.getProduct(item.getProductId());
                    OrderItemResponse itemResponse = new OrderItemResponse();
                    itemResponse.setProductId(item.getProductId());
                    itemResponse.setProductName(productResponse.getName());
                    itemResponse.setQty(item.getQty());
                    itemResponse.setPriceAtPurchase(item.getPriceAtPurchase());
                    return itemResponse;
                }).toList();
        responseDto.setItems(itemList);

        double total = OrderCalculator.calculateTotalAmount(savedOrder.getItems());
        responseDto.setTotalAmount(total);
        return  responseDto;
    }

    @Override
    @Transactional
    public Page<OrderResponse> getMyOrders(String userEmail, Pageable pageable) {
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
            InventoryResponse inventoryResponse =
                    productClient.getStock(item.getProductId());
            ProductResponse productResponse =
                    productClient.getProduct(item.getProductId());
            if (Objects.isNull(productResponse)) {
                throw new EntityNotFoundException("Inventory not found for product " +
                        item.getProductId());
            }
            productClient.setStock(item.getProductId(),
                    inventoryResponse.getAvailableQty()+item.getQty());
        }
        order.setStatus(OrderStatus.CANCELLED);
        Order savedOrder = orderRepository.save(order);
        return toOrderResponseDTO(savedOrder);
    }

    @Override
    public List<TopProductResponse> getTopSellingProducts(Integer limit) {
        List<TopProductResponse> productResponses =
                orderItemRepository.findTopSellingProduct(PageRequest.of(0,Math.min(limit,10)));
        productResponses.forEach(prd->{
           ProductResponse productResponse =
                   productClient.getProduct(prd.getProductId());
           prd.setProductName(productResponse.getName());
        });
        return productResponses;
    }
}
