package com.mycart.order_service.order.service;

import com.mycart.order_service.order.dto.CreateOrderRequest;
import com.mycart.order_service.order.dto.OrderResponse;
import com.mycart.order_service.order.dto.TopProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface OrderService {
    OrderResponse createOrder(String userEmail, CreateOrderRequest request);
    Page<OrderResponse> getMyOrders(String userEmail, Pageable pageable);
    OrderResponse getMyOrderById(String userEmail, Long orderId);
    OrderResponse cancelMyOrder(String userEmail, Long orderId);

    List<TopProductResponse> getTopSellingProducts(Integer limit);
}
