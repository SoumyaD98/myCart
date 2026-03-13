package com.mycart.order_inventory_service.user.controller;

import com.mycart.order_inventory_service.user.dto.MeResponse;
import com.mycart.order_inventory_service.user.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping
public class MeController {
   private final UserService userService;

    public MeController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "basicAuth")
    public MeResponse getMe(Principal principal){
        return userService.getMe(principal.getName());
    }
}
