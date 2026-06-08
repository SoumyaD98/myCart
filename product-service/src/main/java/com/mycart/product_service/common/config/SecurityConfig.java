package com.mycart.product_service.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
//        http
//                .cors(Customizer.withDefaults())
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(
//                                "/auth/**",
//                                "/swagger-ui/**",
//                                "/v3/api-docs/**",
//                                "/h2-console/**",
//                                "/error"
//                        )
//                        .permitAll()
//                        .requestMatchers(HttpMethod.OPTIONS,"/**")
//                        .permitAll()
//
//                        //hasRole("X") automatically **adds the "ROLE_" prefix**. So hasRole("ADMIN")≈hasAuthority("ROLE_ADMIN")`.
////                        .requestMatchers("/admin/**").hasRole("ADMIN")
////                        .requestMatchers("/customer/**").hasAnyRole("CUSTOMER","ADMIN")
////                        .requestMatchers("/products/**").permitAll()
////                        .requestMatchers("/register/**").permitAll()
////                        .requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
////                        .anyRequest().authenticated())
//                        .anyRequest().permitAll())
//                       .httpBasic(Customizer.withDefaults());
//
//        http.headers(headers->
//                headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable));
//        return http.build();
//    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public CorsConfigurationSource corsConfigurationSource(){
//        CorsConfiguration config = new CorsConfiguration();
//
//        config.setAllowedOrigins(List.of("http://localhost:3000"));
//        config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS","PATCH"));
//        config.setAllowedHeaders(List.of("*"));
//
//        config.setExposedHeaders(List.of("Authorization"));
//
//        config.setAllowCredentials(true);
//
//        UrlBasedCorsConfigurationSource source =
//                new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**",config);
//        return source;
//    }

}
