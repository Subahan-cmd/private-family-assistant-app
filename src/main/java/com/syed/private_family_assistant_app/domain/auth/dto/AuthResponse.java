package com.syed.private_family_assistant_app.domain.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for authentication responses containing JWT token.
 */
public record AuthResponse(
        @JsonProperty("access_token")
        String accessToken,

        @JsonProperty("token_type")
        String tokenType,

        @JsonProperty("expires_in")
        long expiresIn,

        @JsonProperty("user")
        UserInfo user
) {
    public static AuthResponse of(String accessToken, long expiresIn, UserInfo user) {
        return new AuthResponse(accessToken, "Bearer", expiresIn, user);
    }

    public record UserInfo(
            Long id,
            String username,
            String email,
            String firstName,
            String lastName,
            String role,
            Long familyId
    ) {}
}

