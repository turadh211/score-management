package com.example.score.config;

import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenManager {
    private final ConcurrentHashMap<String, Long> tokens = new ConcurrentHashMap<>();

    public String createToken(Long userId) {
        String token = UUID.randomUUID().toString().replace("-", "");
        tokens.put(token, userId);
        return token;
    }

    public Long getUserId(String token) {
        if (token == null) {
            return null;
        }
        return tokens.get(token);
    }

    public void removeToken(String token) {
        if (token != null) {
            tokens.remove(token);
        }
    }
}