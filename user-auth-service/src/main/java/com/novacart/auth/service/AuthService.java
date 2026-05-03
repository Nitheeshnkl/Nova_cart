package com.novacart.auth.service;

import jakarta.servlet.http.HttpServletResponse;
import com.novacart.auth.dto.AuthRequest;
import com.novacart.auth.dto.SignUpRequest;
import com.novacart.auth.entity.UserCredential;

public interface AuthService {
    String saveUser(SignUpRequest userCredential);
    String generateToken(AuthRequest authRequest, HttpServletResponse response);
    void validateToken(String token);
}
