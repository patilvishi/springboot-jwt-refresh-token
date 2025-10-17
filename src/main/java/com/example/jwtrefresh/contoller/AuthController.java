package com.example.jwtrefresh.controller;

import com.example.jwtrefresh.model.*;
import com.example.jwtrefresh.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        userService.authenticate(request.getUsername(), request.getPassword());

        String accessToken = jwtService.generateToken(request.getUsername(), false);
        String refreshToken = jwtService.generateToken(request.getUsername(), true);

        refreshTokenService.storeToken(request.getUsername(), refreshToken);

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest request) {
        String username = jwtService.extractUsername(request.getRefreshToken());

        if (refreshTokenService.validateRefreshToken(username, request.getRefreshToken())) {
            String newAccessToken = jwtService.generateToken(username, false);
            return ResponseEntity.ok(new AuthResponse(newAccessToken, request.getRefreshToken()));
        }

        return ResponseEntity.status(403).build();
    }
}
