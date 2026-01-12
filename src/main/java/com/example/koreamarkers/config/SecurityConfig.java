package com.example.koreamarkers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/index.html", "/signup", "/login", "/fail", "/logout", "/dashboard", "/api/**", "/static/**", "/css/**", "/js/**", "/images/**")
                .permitAll()
                .anyRequest()
                .permitAll()
            )
            // 로그아웃 비활성화
            .logout(logout -> logout.disable())
            .csrf(csrf -> csrf.disable());
        
        return http.build();
    }
}
