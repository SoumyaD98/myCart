package com.mycart.order_service.order.controller;

import com.mycart.order_service.order.dto.TopProductResponse;
import com.mycart.order_service.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public")
public class ProductController {

    private final OrderService orderService;

    public ProductController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/top")
    public List<TopProductResponse> getTopSellingProducts(@RequestParam(defaultValue = "5") Integer limit){
        System.out.println("PUBLIC API HIT");
        return orderService.getTopSellingProducts(limit);
    }
}
