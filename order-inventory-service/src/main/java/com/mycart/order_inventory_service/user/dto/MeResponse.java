package com.mycart.order_inventory_service.user.dto;

import com.mycart.order_inventory_service.user.enums.Roles;

public class MeResponse {
    private String email;
    private Roles role;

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
