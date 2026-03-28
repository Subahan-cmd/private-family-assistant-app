package com.syed.private_family_assistant_app.application.auth.service;

import com.syed.private_family_assistant_app.domain.auth.dto.AuthResponse;
import com.syed.private_family_assistant_app.domain.auth.dto.LoginRequest;
import com.syed.private_family_assistant_app.domain.auth.dto.RegisterRequest;

/**
 * Authentication service interface - defines authentication operations.
 */
public interface AuthenticationService {

    /**
     * Authenticate user with email and password.
     */
    AuthResponse login(LoginRequest loginRequest);

    /**
     * Register new user.
     */
    AuthResponse register(RegisterRequest registerRequest);

    /**
     * Validate and refresh JWT token.
     */
    AuthResponse refreshToken(String token);

    /**
     * Logout user (invalidate token).
     */
    void logout(String token);
}

