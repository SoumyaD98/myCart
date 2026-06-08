package com.example.api_gateway.security;

import io.jsonwebtoken.Claims;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtGatewayFilter implements GlobalFilter , Ordered {

    private final JwtUtil jwtUtil;

    public JwtGatewayFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }


    @Override
    public int getOrder() {
        return -1; // IMPORTANT TO RUN IT BEFORE EVERYTHING ELSE
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();
        System.out.println("Path: "+path);
        System.out.println("Method"+exchange.getRequest().getMethod().name());
        // ===== FOR FRONTEND REQUESTS =====
        if (exchange.getRequest().getMethod().name().equals("OPTIONS")) {
            return chain.filter(exchange);
        }

        // ===== PUBLIC =====
        if (path.startsWith("/products") && !path.startsWith("/products/admin/")
                || path.startsWith("/inventory") && !path.startsWith("/inventory/admin/")
                || path.startsWith("/auth/")
                || path.startsWith("/register")
                || path.startsWith("/public/")) {
            System.out.println("INSIDE PUBLIC");
            return chain.filter(exchange);
        }

        // ===== ADMIN ONLY =====
        if (path.startsWith("/products/admin/")
                || path.startsWith("/inventory/admin/")
                || path.startsWith("/admin/")) {
            System.out.println("INSIDE ADMIN");
            return validateJwt(exchange, chain, true);
        }

        // ===== AUTHENTICATED (ADMIN + CUSTOMER) =====
        if (path.startsWith("/orders/")
                || path.equals("/me")) {
            System.out.println("INSIDE AUTH");
            return validateJwt(exchange, chain, false);
        }

        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }

    private Mono<Void> validateJwt(ServerWebExchange exchange,
                                   GatewayFilterChain chain,
                                   boolean adminOnly) {

        String header = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");
        System.out.println("INSIDE VALIDATE");
        if (header == null || !header.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        try {
            Claims claims = jwtUtil.extractClaims(header.substring(7));
            String role = claims.get("role", String.class);

            if (adminOnly && !"ADMIN".equals(role)) {
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }

            ServerWebExchange mutated = exchange.mutate()
                    .request(req -> req.headers(headers -> {
                        headers.add("X-User", claims.getSubject());
                        headers.add("X-Role", role);
                    }))
                    .build();

            return chain.filter(mutated);

        } catch (Exception e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }
}
