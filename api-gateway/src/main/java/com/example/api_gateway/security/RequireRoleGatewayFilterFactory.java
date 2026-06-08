package com.example.api_gateway.security;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class RequireRoleGatewayFilterFactory
        extends AbstractGatewayFilterFactory<RequireRoleGatewayFilterFactory.Config> {

    public RequireRoleGatewayFilterFactory() {
        super(Config.class);
    }

    public static class Config {
        private String role;

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            String userRole = exchange.getRequest()
                    .getHeaders()
                    .getFirst("X-Role");

            if (userRole == null || !userRole.equals(config.getRole())) {
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }

            return chain.filter(exchange);
        };
    }
}