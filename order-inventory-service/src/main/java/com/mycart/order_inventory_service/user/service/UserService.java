package com.mycart.order_inventory_service.user.service;

import com.mycart.order_inventory_service.user.dto.MeResponse;
import com.mycart.order_inventory_service.user.dto.RegisterRequest;
import com.mycart.order_inventory_service.user.dto.UserResponse;
import com.mycart.order_inventory_service.user.enums.Roles;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {
    UserDetails loadUserByUsername(String username);

    UserResponse registerUser(RegisterRequest registerRequest);
    UserResponse createUserAdmin(RegisterRequest registerRequest, Roles role);
    MeResponse getMe(String email);
}
