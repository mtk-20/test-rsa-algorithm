package com.example.rsa.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;

@Configuration
public class SecurityConfig {

    @Bean
    public KeyPair keyPair() throws NoSuchAlgorithmException {
        return RsaUtil.getKeyPair();
    }
}
