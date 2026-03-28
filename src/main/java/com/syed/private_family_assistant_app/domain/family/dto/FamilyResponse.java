package com.syed.private_family_assistant_app.domain.family.dto;

import java.time.LocalDateTime;

/**
 * DTO for family responses.
 */
public record FamilyResponse(
        Long id,
        String name,
        String description,
        Long ownerId,
        String address,
        String phoneNumber,
        String status,
        Integer memberCount,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

