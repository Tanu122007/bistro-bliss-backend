package com.bistrobliss.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration // Marks this class as a source of bean definitions
public class SecurityConfig {

    @Bean // Tells Spring to create and manage an instance of BCryptPasswordEncoder
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}