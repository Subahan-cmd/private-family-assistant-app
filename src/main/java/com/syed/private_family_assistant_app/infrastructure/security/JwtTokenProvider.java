package com.syed.private_family_assistant_app.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT Token provider for creating and validating tokens.
 * Uses HS512 algorithm for token signing.
 */
@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    @Value("${spring.security.jwt.secret:your-secret-key-change-in-production-min-256-bits}")
    private String jwtSecret;

    @Value("${spring.security.jwt.expiration:86400000}")
    private int jwtExpiration;

    /**
     * Generate JWT token from authentication.
     */
    public String generateToken(Authentication authentication) {
        var user = authentication.getPrincipal();
        return generateToken(user.toString());
    }

    /**
     * Generate JWT token for a user identifier.
     */
    public String generateToken(String userIdentifier) {
        return buildToken(userIdentifier, jwtExpiration);
    }

    /**
     * Generate JWT token with custom expiration.
     */
    public String generateToken(String userIdentifier, long expirationMs) {
        return buildToken(userIdentifier, expirationMs);
    }

    /**
     * Get user identifier from token.
     */
    public String getUserIdFromToken(String token) {
        return getClaims(token).getSubject();
    }

    /**
     * Get expiration date from token.
     */
    public Date getExpirationDateFromToken(String token) {
        return getClaims(token).getExpiration();
    }

    /**
     * Check if token is expired.
     */
    public boolean isTokenExpired(String token) {
        try {
            return getExpirationDateFromToken(token).before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Validate JWT token.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    private String buildToken(String userIdentifier, long expirationMs) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMs);

        return Jwts.builder()
                .subject(userIdentifier)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }
}

