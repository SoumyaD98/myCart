package com.mycart.order_service.user.controller;

import com.mycart.order_service.user.dto.RegisterRequest;
import com.mycart.order_service.user.dto.UserResponse;
import com.mycart.order_service.user.enums.Roles;
import com.mycart.order_service.user.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.EnumSet;

import static com.mycart.order_service.user.enums.Roles.ADMIN;
import static com.mycart.order_service.user.enums.Roles.CUSTOMER;

@RestController
@RequestMapping
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser(@Valid @RequestBody RegisterRequest registerRequest){
        return userService.registerUser(registerRequest);

    }

    @PostMapping("/admin/create")
    public UserResponse createUserAdmin(@Valid @RequestBody RegisterRequest registerRequest,
                                        @RequestParam Roles role){
        if (!EnumSet.of(ADMIN, CUSTOMER).contains(role)) {
            throw new IllegalArgumentException("Invalid role");
        }
        return userService.createUserAdmin(registerRequest,role);
    }


}
