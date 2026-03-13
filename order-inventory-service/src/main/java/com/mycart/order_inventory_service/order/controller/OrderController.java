package com.mycart.order_inventory_service.order.controller;

import com.mycart.order_inventory_service.order.dto.CreateOrderRequest;
import com.mycart.order_inventory_service.order.dto.OrderResponse;
import com.mycart.order_inventory_service.order.service.OrderService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@SecurityRequirement(name = "basicAuth")
@RequestMapping("/customer/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request,
                                Principal principal){
        return orderService.createOrder(principal.getName(), request);
    }

//    @GetMapping
//    public List<OrderResponse> myOrders(Principal principal){
//        return orderService.getMyOrders(principal.getName());
//    }

    @GetMapping
    public Page<OrderResponse> myOrders(Principal principal, Pageable pageable){
        return orderService.getMyOrders(principal.getName(),pageable);
    }

    @GetMapping("/{orderId}")
    public OrderResponse myOrderById(@PathVariable Long orderId, Principal principal){
        return orderService.getMyOrderById(principal.getName(),orderId);
    }

    @PatchMapping("/{orderId}/cancel")
    public OrderResponse cancel(@PathVariable Long orderId, Principal principal){
        return orderService.cancelMyOrder(principal.getName(), orderId);
    }


}
