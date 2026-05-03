package com.novacart.auth.service;

import org.springframework.security.core.Authentication;

public interface JwtService {
    void validateToken(final String token);
    String generateToken(Authentication authentication);
    String generateToken(String username);
    String generateRefreshToken(String username);
    boolean validateRefreshToken(String token);
    String getUsernameFromRefreshToken(String token);
}
