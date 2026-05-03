package com.novacart.auth.service;

import com.novacart.auth.entity.RefreshToken;
import com.novacart.auth.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final StringRedisTemplate redisTemplate;

    private static final String BLACKLIST_PREFIX = "blacklist:";
    private static final long REFRESH_TTL_DAYS = 7;

    @Transactional
    public RefreshToken create(String username) {
        refreshTokenRepository.deleteByUsername(username);
        String token = jwtService.generateRefreshToken(username);
        return refreshTokenRepository.save(
            RefreshToken.builder()
                .token(token)
                .username(username)
                .expiresAt(Instant.now().plus(Duration.ofDays(REFRESH_TTL_DAYS)))
                .revoked(false)
                .build()
        );
    }

    public boolean isBlacklisted(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(BLACKLIST_PREFIX + token));
    }

    public void blacklist(String token, Duration ttl) {
        redisTemplate.opsForValue().set(BLACKLIST_PREFIX + token, "revoked", ttl);
    }

    public RefreshToken validate(String token) {
        if (isBlacklisted(token)) throw new RuntimeException("Token is blacklisted");
        return refreshTokenRepository.findByToken(token)
            .filter(rt -> !rt.isRevoked())
            .filter(rt -> rt.getExpiresAt().isAfter(Instant.now()))
            .orElseThrow(() -> new RuntimeException("Invalid or expired refresh token"));
    }

    @Transactional
    public void revokeAllForUser(String username) {
        refreshTokenRepository.deleteByUsername(username);
    }
}
