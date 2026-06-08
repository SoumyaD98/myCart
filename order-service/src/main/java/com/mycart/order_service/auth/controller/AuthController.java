package com.mycart.order_service.auth.controller;


import com.mycart.order_service.auth.dto.LoginRequest;
import com.mycart.order_service.auth.jwt.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
//            System.out.println("LOGIN REQUEST: " + request.username() + " / " + request.password());
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.username(),
                                    request.password()
                            )
                    );

            UserDetails user = (UserDetails) authentication.getPrincipal();

            String role = user.getAuthorities()
                    .iterator()
                    .next()
                    .getAuthority(); // ROLE_ADMIN

            String token = jwtUtil.generateToken(
                    user.getUsername(),
                    role.replace("ROLE_", "")
            );

            return ResponseEntity.ok(token);

        } catch (AuthenticationException ex) {
            // ✅ THIS is the key line
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password"+ex.toString());
        }
    }
}


