package com.mycart.order_inventory_service.order.service;

import com.mycart.order_inventory_service.order.dto.CreateOrderRequest;
import com.mycart.order_inventory_service.order.dto.OrderResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


public interface OrderService {
    OrderResponse createOrder(String userEmail, CreateOrderRequest request);
    Page<OrderResponse> getMyOrders(String userEmail, Pageable pageable);
    OrderResponse getMyOrderById(String userEmail, Long orderId);
    OrderResponse cancelMyOrder(String userEmail, Long orderId);

}
