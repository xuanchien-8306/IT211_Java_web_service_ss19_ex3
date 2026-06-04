package com.bai_03.repository;

import com.bai_03.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByUserId(Long userId);

    void deleteByUserIdAndDeviceId(Long userId,
                                   String deviceId);

    void deleteByExpiryDateBefore(Instant now);
}