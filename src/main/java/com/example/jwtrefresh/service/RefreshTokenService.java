package com.example.jwtrefresh.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RefreshTokenService {

    private final Map<String, String> refreshTokenStore = new HashMap<>();

    public void storeToken(String username, String refreshToken) {
        refreshTokenStore.put(username, refreshToken);
    }

    public boolean validateRefreshToken(String username, String refreshToken) {
        return refreshToken.equals(refreshTokenStore.get(username));
    }

    public void revokeToken(String username) {
        refreshTokenStore.remove(username);
    }
}
