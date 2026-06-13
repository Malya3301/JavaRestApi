package org.example.resttest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Отключаем CSRF, так как мы делаем REST API (иначе POST запросы блокируются)
                .csrf(csrf -> csrf.disable())

                // 2. Настраиваем права доступа
                .authorizeHttpRequests(auth -> auth
                        // Разрешаем ВСЕ запросы без проверки логина/пароля
                        // Это нужно для тестирования регистрации и входа
                        .anyRequest().permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}