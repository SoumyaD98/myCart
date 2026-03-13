package com.mycart.order_inventory_service.user.controller;

import com.mycart.order_inventory_service.user.dto.RegisterRequest;
import com.mycart.order_inventory_service.user.dto.UserResponse;
import com.mycart.order_inventory_service.user.enums.Roles;
import com.mycart.order_inventory_service.user.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser(@Valid @RequestBody RegisterRequest registerRequest){
        return userService.registerUser(registerRequest);
    }

    @PostMapping("/admin/create")
    @SecurityRequirement(name = "basicAuth")
    public UserResponse createUserAdmin(@Valid @RequestBody RegisterRequest registerRequest,
                                        @RequestParam Roles role){
        return userService.createUserAdmin(registerRequest,role);
    }


}
