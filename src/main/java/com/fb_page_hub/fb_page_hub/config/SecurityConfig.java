package com.fb_page_hub.fb_page_hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // Swagger
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**"
                ).permitAll()

                // GET all users
                .requestMatchers(
                    HttpMethod.GET,
                    "/v1/register"
                ).permitAll()

                // POST create user
                .requestMatchers(
                    HttpMethod.POST,
                    "/v1/register"
                ).permitAll()

                // PUT update user
                .requestMatchers(
                    HttpMethod.PUT,
                    "/v1/register/{id}"
                ).permitAll()

                // DELETE user
                .requestMatchers(
                    HttpMethod.DELETE,
                    "/v1/register/{id}"
                ).permitAll()
                // ========================= Login =========================
                // Start Login endpoint
                // ==========================================================


                // ========================== End Login ==========================
                // end Login endpoint

                // Other requests
                .anyRequest().permitAll()
            )

            .httpBasic(httpBasic -> httpBasic.disable())
            .formLogin(form -> form.disable());

        return http.build();
    }
}