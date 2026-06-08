package com.mycart.order_service.auth.dto;

public record LoginRequest(
        String username,
        String password
) {}