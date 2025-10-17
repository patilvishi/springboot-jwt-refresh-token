package com.example.jwtrefresh.model;

import lombok.Data;

@Data
public class RefreshTokenRequest {
    private String refreshToken;
}
