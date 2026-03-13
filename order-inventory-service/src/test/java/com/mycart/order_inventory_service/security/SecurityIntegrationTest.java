package com.mycart.order_inventory_service.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SecurityIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    //get() is a static method inside the class MockMvcRequestBuilders.
    @Test
    void products_isAccessibleWithoutLogin() throws Exception{
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk());
    }

    @Test
    void customer_cannotAccess_admin_endpoints() throws  Exception{
        mockMvc.perform(post("/admin/products")
                .with(httpBasic("customer@test.com","cust123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"X\",\"price\":1000}"))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCanAccessAdminEndpoints() throws Exception{
        mockMvc.perform(get("/products")
                .with(httpBasic("admin@test.com","admin123")))
                .andExpect(status().isOk());
    }
}
