package com.syed.private_family_assistant_app.application.auth.service;

import com.syed.private_family_assistant_app.common.exception.DuplicateResourceException;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.auth.dto.AuthResponse;
import com.syed.private_family_assistant_app.domain.auth.dto.LoginRequest;
import com.syed.private_family_assistant_app.domain.auth.dto.RegisterRequest;
import com.syed.private_family_assistant_app.domain.auth.model.Role;
import com.syed.private_family_assistant_app.domain.auth.model.User;
import com.syed.private_family_assistant_app.domain.auth.repository.UserRepository;
import com.syed.private_family_assistant_app.infrastructure.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Authentication service implementation with JWT token management.
 * Handles user login, registration, and token refresh operations.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final JwtTokenProvider tokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Value("${spring.security.jwt.expiration:86400000}")
    private long jwtExpiration;

    /**
     * Authenticate user with email and password.
     */
    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        log.info("Attempting login for user: {}", loginRequest.email());

        User user = userRepository.findByEmail(loginRequest.email())
                .orElseThrow(() -> new ResourceNotFoundException("User", loginRequest.email()));

        if (!passwordEncoder.matches(loginRequest.password(), user.getPassword())) {
            log.warn("Invalid password for user: {}", loginRequest.email());
            throw new BadCredentialsException("Invalid credentials");
        }

        if (!user.isEnabled()) {
            throw new BadCredentialsException("Account is disabled");
        }

        // Update last login
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        String token = tokenProvider.generateToken(user.getEmail());
        log.info("Login successful for user: {}", loginRequest.email());

        return AuthResponse.of(
                token,
                jwtExpiration,
                buildUserInfo(user)
        );
    }

    /**
     * Register new user.
     */
    @Override
    public AuthResponse register(RegisterRequest registerRequest) {
        log.info("Attempting registration for user: {}", registerRequest.email());

        if (userRepository.existsByEmail(registerRequest.email())) {
            throw new DuplicateResourceException("User", "email", registerRequest.email());
        }

        if (userRepository.existsByUsername(registerRequest.username())) {
            throw new DuplicateResourceException("User", "username", registerRequest.username());
        }

        User user = User.builder()
                .username(registerRequest.username())
                .email(registerRequest.email())
                .password(passwordEncoder.encode(registerRequest.password()))
                .firstName(registerRequest.firstName())
                .lastName(registerRequest.lastName())
                .familyId(registerRequest.familyId())
                .role(Role.FAMILY_MEMBER)
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
        log.info("User registered successfully: {}", registerRequest.email());

        String token = tokenProvider.generateToken(user.getEmail());

        return AuthResponse.of(
                token,
                jwtExpiration,
                buildUserInfo(user)
        );
    }

    /**
     * Validate and refresh JWT token.
     */
    @Override
    public AuthResponse refreshToken(String token) {
        if (!tokenProvider.validateToken(token)) {
            throw new BadCredentialsException("Invalid or expired token");
        }

        String userEmail = tokenProvider.getUserIdFromToken(token);
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", userEmail));

        String newToken = tokenProvider.generateToken(user.getEmail());

        return AuthResponse.of(
                newToken,
                jwtExpiration,
                buildUserInfo(user)
        );
    }

    /**
     * Logout user (invalidate token).
     * Note: In production, consider implementing a token blacklist/revocation mechanism.
     */
    @Override
    public void logout(String token) {
        // Token invalidation logic can be extended with a token blacklist
        // For now, the token will be rejected on the next validation
        log.info("User logged out. Token invalidation delegated to client.");
    }

    private AuthResponse.UserInfo buildUserInfo(User user) {
        return new AuthResponse.UserInfo(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole().name(),
                user.getFamilyId()
        );
    }
}

