package com.syed.private_family_assistant_app.domain.document.dto;

import java.time.LocalDateTime;

/**
 * DTO for document responses.
 */
public record DocumentResponse(
        Long id,
        Long familyId,
        String fileName,
        String fileType,
        Long fileSize,
        String documentType,
        Long uploadedBy,
        LocalDateTime uploadedAt,
        String description,
        Boolean isPublic,
        LocalDateTime expiryDate
) {}

