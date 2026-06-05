package com.mustafa.servicefinderapi1.auth.service;

import com.mustafa.servicefinderapi1.auth.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mustafa.servicefinderapi1.auth.entity.RefreshToken;
import com.mustafa.servicefinderapi1.user.entity.User;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Optional;
import com.mustafa.servicefinderapi1.exception.InvalidCredentialsException;


@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;


    public RefreshToken createRefreshToken(User user) {

        RefreshToken refreshToken = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .user(user)
                .expiryDate(LocalDateTime.now().plusDays(7))
                .revoked(false)
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken validateRefreshToken(String token) {

        RefreshToken refreshToken = findByToken(token)
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid refresh token"));

        if (refreshToken.isRevoked()) {
            throw new InvalidCredentialsException("Refresh token revoked");
        }

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new InvalidCredentialsException("Refresh token expired");
        }

        return refreshToken;
    }

    public void revokeToken(String token) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByTokenAndRevokedFalse(token)
                        .orElseThrow(() ->
                                new InvalidCredentialsException("Invalid refresh token"));

        refreshToken.setRevoked(true);

        refreshTokenRepository.save(refreshToken);
    }
}