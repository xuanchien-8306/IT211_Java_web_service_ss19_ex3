package com.bai_03.service;

import com.bai_03.entity.RefreshToken;
import com.bai_03.repository.RefreshTokenRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(Long userId,
                                           String deviceId) {

        RefreshToken token = RefreshToken.builder()
                .userId(userId)
                .deviceId(
                        deviceId == null
                                ? UUID.randomUUID().toString()
                                : deviceId)
                .token(UUID.randomUUID().toString())
                .expiryDate(
                        Instant.now()
                                .plus(7, ChronoUnit.DAYS))
                .build();

        return repository.save(token);
    }

    @Transactional
    public void logout(Long userId,
                       String deviceId) {

        repository.deleteByUserIdAndDeviceId(
                userId,
                deviceId
        );
    }

    @Transactional
    public void logoutAllDevices(Long userId) {

        repository.deleteByUserId(userId);
    }

    public void cleanupExpiredTokens() {

        repository.deleteByExpiryDateBefore(
                Instant.now()
        );
    }
}
