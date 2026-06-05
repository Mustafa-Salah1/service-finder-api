package com.mustafa.servicefinderapi1.auth.service;

import com.mustafa.servicefinderapi1.auth.dto.AuthResponse;
import com.mustafa.servicefinderapi1.auth.dto.RegisterRequest;
import com.mustafa.servicefinderapi1.auth.dto.LoginRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(String refreshToken);
    void logout(String refreshToken);
}