package com.novacart.auth.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import com.novacart.common.dto.ApiResponse;
import com.novacart.auth.dto.AuthRequest;
import com.novacart.auth.dto.SignUpRequest;
import com.novacart.auth.dto.UserDto;
import com.novacart.auth.entity.RefreshToken;
import com.novacart.auth.exception.AuthException;
import com.novacart.auth.service.AuthService;
import com.novacart.auth.service.JwtService;
import com.novacart.auth.service.RefreshTokenService;
import com.novacart.auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.LocalDateTime;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> addNewUser(@RequestBody SignUpRequest signUpRequest) {
        try {
            String message = authService.saveUser(signUpRequest);
            ApiResponse<String> apiResponse = new ApiResponse<>(message, HttpStatus.CREATED.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        }
        catch(AuthException e){
            ApiResponse<String> apiResponse = new ApiResponse<>(e.getMessage(), e.getStatus().value());
            return new ResponseEntity<>(apiResponse, e.getStatus());
        }
        catch(Exception e){
            ApiResponse<String> apiResponse = new ApiResponse<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/token")
    public ResponseEntity<ApiResponse<String>> getToken(@RequestBody AuthRequest authRequest, HttpServletResponse response) {
        try {
            Authentication authenticate = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
            if (authenticate.isAuthenticated()) {
                String generateToken = authService.generateToken(authRequest, response);
                ApiResponse<String> apiResponse = new ApiResponse<>(generateToken, HttpStatus.OK.value());
                return new ResponseEntity<>(apiResponse, HttpStatus.OK);
            } else {
                ApiResponse<String> apiResponse = new ApiResponse<>("Invalid access!", HttpStatus.BAD_REQUEST.value());
                return new ResponseEntity<>(apiResponse, HttpStatus.OK);
            }
        }catch(Exception e){
            ApiResponse<String> apiResponse = new ApiResponse<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/validate")
    public ResponseEntity<ApiResponse<String>> validateToken(@RequestParam("token") String token) {
        try {
            authService.validateToken(token);
            ApiResponse<String> apiResponse = new ApiResponse<>("Token is valid", HttpStatus.OK.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        }catch(Exception e){
            ApiResponse<String> apiResponse = new ApiResponse<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<?>> getCurrentUser(@AuthenticationPrincipal UserDetails currentUser) {
        try {
            UserDto userDto = userService.getUserByUsername(currentUser.getUsername());
            ApiResponse<UserDto> apiResponse = new ApiResponse<>(userDto, HttpStatus.OK.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            ApiResponse<String> apiResponse = new ApiResponse<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(
            @CookieValue(name = "token", required = false) String accessToken,
            @CookieValue(name = "refreshToken", required = false) String refreshToken,
            HttpServletResponse response) {

        if (accessToken != null) {
            refreshTokenService.blacklist(accessToken, Duration.ofMinutes(30));
        }
        if (refreshToken != null) {
            refreshTokenService.blacklist(refreshToken, Duration.ofDays(7));
            try {
                String username = jwtService.getUsernameFromRefreshToken(refreshToken);
                refreshTokenService.revokeAllForUser(username);
            } catch (Exception ignored) {}
        }

        Cookie clearAccess = new Cookie("token", "");
        clearAccess.setHttpOnly(true);
        clearAccess.setPath("/");
        clearAccess.setMaxAge(0);

        Cookie clearRefresh = new Cookie("refreshToken", "");
        clearRefresh.setHttpOnly(true);
        clearRefresh.setPath("/api/v1/auth/refresh");
        clearRefresh.setMaxAge(0);

        response.addCookie(clearAccess);
        response.addCookie(clearRefresh);

        return ResponseEntity.ok(new ApiResponse<>(LocalDateTime.now(), "Logged out successfully", 200));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<String>> refresh(
            @CookieValue(name = "refreshToken", required = false) String refreshToken,
            HttpServletResponse response) {

        if (refreshToken == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>("No refresh token", 401));
        }

        try {
            RefreshToken rt = refreshTokenService.validate(refreshToken);

            refreshTokenService.blacklist(refreshToken, Duration.ofDays(7));
            refreshTokenService.revokeAllForUser(rt.getUsername());

            String newAccess = jwtService.generateToken(rt.getUsername());
            RefreshToken newRt = refreshTokenService.create(rt.getUsername());

            Cookie accessCookie = new Cookie("token", newAccess);
            accessCookie.setHttpOnly(true);
            accessCookie.setPath("/");
            accessCookie.setMaxAge(1800);

            Cookie rtCookie = new Cookie("refreshToken", newRt.getToken());
            rtCookie.setHttpOnly(true);
            rtCookie.setPath("/api/v1/auth/refresh");
            rtCookie.setMaxAge(604800);

            response.addCookie(accessCookie);
            response.addCookie(rtCookie);

            return ResponseEntity.ok(new ApiResponse<>("Token refreshed", 200));
        } catch (Exception e) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(e.getMessage(), 401));
        }
    }
}
