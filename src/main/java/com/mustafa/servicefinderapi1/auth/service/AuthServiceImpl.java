package com.mustafa.servicefinderapi1.auth.service;

import com.mustafa.servicefinderapi1.auth.dto.RegisterRequest;
import com.mustafa.servicefinderapi1.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mustafa.servicefinderapi1.auth.dto.AuthResponse;
import com.mustafa.servicefinderapi1.user.entity.Role;
import com.mustafa.servicefinderapi1.user.entity.User;
import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.mustafa.servicefinderapi1.exception.ResourceAlreadyExistsException;
import com.mustafa.servicefinderapi1.auth.dto.LoginRequest;
import com.mustafa.servicefinderapi1.exception.InvalidCredentialsException;
import com.mustafa.servicefinderapi1.security.JwtService;
import com.mustafa.servicefinderapi1.auth.entity.RefreshToken;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResourceAlreadyExistsException("Username already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return AuthResponse.builder()
                .message("User registered successfully")
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository
                .findByUsernameOrEmail(
                        request.getUsernameOrEmail(),
                        request.getUsernameOrEmail()
                )
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getUsername());

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(token)
                .refreshToken(refreshToken.getToken())
                .build();
    }

    @Override
    public AuthResponse refreshToken(String refreshToken) {

        RefreshToken token =
                refreshTokenService.validateRefreshToken(refreshToken);

        String accessToken =
                jwtService.generateAccessToken(
                        token.getUser().getUsername()
                );

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public void logout(String refreshToken) {

        refreshTokenService.revokeToken(refreshToken);
    }
}