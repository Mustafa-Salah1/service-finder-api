package com.mustafa.servicefinderapi1.auth.controller;

import com.mustafa.servicefinderapi1.auth.dto.AuthResponse;
import com.mustafa.servicefinderapi1.auth.dto.RegisterRequest;
import com.mustafa.servicefinderapi1.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.mustafa.servicefinderapi1.auth.dto.LoginRequest;
import com.mustafa.servicefinderapi1.auth.dto.RefreshTokenRequest;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @GetMapping("/test")
    public String test() {
        return "Auth Controller Working";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(
            @RequestBody RefreshTokenRequest request
    ) {
        return authService.refreshToken(
                request.getRefreshToken()
        );
    }

    @PostMapping("/logout")
    public void logout(
            @RequestBody RefreshTokenRequest request
    ) {
        authService.logout(
                request.getRefreshToken()
        );
    }
}