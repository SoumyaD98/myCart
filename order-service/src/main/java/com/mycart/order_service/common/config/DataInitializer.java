package com.mycart.order_service.common.config;

import com.mycart.order_service.user.enums.Roles;
import com.mycart.order_service.user.model.User;
import com.mycart.order_service.user.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Profile("dev")
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository,
                                PasswordEncoder passwordEncoder){
        return args -> {
            if(!userRepository.existsByEmail("admin@test.com")){
                User admin = new User();
                admin.setEmail("admin@test.com");
                admin.setPasswordHash(passwordEncoder.encode("admin123"));
                admin.setRole(Roles.ADMIN);
                userRepository.save(admin);
            }
            if(!userRepository.existsByEmail("customer@test.com")){
                User customer = new User();
                customer.setEmail("customer@test.com");
                customer.setPasswordHash(passwordEncoder.encode("cust123"));
                customer.setRole(Roles.CUSTOMER);
                userRepository.save(customer);

            }
            if(!userRepository.existsByEmail("customer2@test.com")){
                User customer = new User();
                customer.setEmail("customer2@test.com");
                customer.setPasswordHash(passwordEncoder.encode("cust123"));
                customer.setRole(Roles.CUSTOMER);
                userRepository.save(customer);

            }
        };
    }
}
