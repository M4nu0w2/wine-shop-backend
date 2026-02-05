package com.example.spring_keycloak;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/public/**").permitAll()
                        .requestMatchers("/api/products/**").permitAll()
                        .requestMatchers("/api/cartitems/**").permitAll()
                        .requestMatchers("/api/cartitems/*").permitAll()
                        .requestMatchers("/api/cart/**").permitAll()
                        .requestMatchers("/api/cart/*").permitAll()
                        .requestMatchers("/api/orders/**").permitAll()
                        .requestMatchers("/api/orders").permitAll()
                        .requestMatchers("/api/orders/*").permitAll()
                        .requestMatchers("/api/user/**").hasRole("USER")
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                // ⚠ qui va il Customizer vuoto
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> {}));

        return http.build();
    }
}
