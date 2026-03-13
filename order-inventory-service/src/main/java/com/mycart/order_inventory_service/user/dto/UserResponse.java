package com.mycart.order_inventory_service.user.dto;

import com.mycart.order_inventory_service.user.enums.Roles;

public class UserResponse {
    private Long id;
    private String email;
    private Roles role;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Roles getRole() {
        return role;
    }

    public void setRole(Roles role) {
        this.role = role;
    }
}
