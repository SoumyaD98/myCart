package com.mycart.order_inventory_service.user.service.impl;

import com.mycart.order_inventory_service.user.dto.MeResponse;
import com.mycart.order_inventory_service.user.dto.RegisterRequest;
import com.mycart.order_inventory_service.user.dto.UserResponse;
import com.mycart.order_inventory_service.user.enums.Roles;
import com.mycart.order_inventory_service.user.model.User;
import com.mycart.order_inventory_service.user.repository.UserRepository;
import com.mycart.order_inventory_service.user.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    //Using UserDetails interface provided by Spring Security to return
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found " + username));
        //Since Spring Security 7 Builder is used instead of Constructor
        return org.springframework.security.core.userdetails.User.withUsername(
                        user.getEmail())
                .password(user.getPasswordHash())
                .authorities("ROLE_" + user.getRole().name())
                .build();
    }

    @Override
    public UserResponse registerUser(RegisterRequest registerRequest) {
        return createUserInternal(registerRequest,Roles.CUSTOMER);
    }

    @Override
    public UserResponse createUserAdmin(RegisterRequest registerRequest, Roles role) {
        return  createUserInternal(registerRequest,role);
    }

    @Override
    public MeResponse getMe(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new EntityNotFoundException("User not found" +
                        "with mail: "+email));
        MeResponse response = new MeResponse();
        response.setEmail(email);
        response.setRole(user.getRole());
        return response;
    }

    private UserResponse createUserInternal(RegisterRequest registerRequest, Roles role) {
        if(userRepository.existsByEmail(registerRequest.getEmail())){
            throw new IllegalArgumentException("Email exists: "+registerRequest.getEmail());
        }
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPasswordHash(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(role);

        User savedUser = userRepository.save(user);
        UserResponse response = new UserResponse();
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());
        response.setId(savedUser.getId());
        return response;
    }

}
