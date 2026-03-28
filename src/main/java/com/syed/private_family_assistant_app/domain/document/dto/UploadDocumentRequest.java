package com.syed.private_family_assistant_app.domain.document.dto;

import com.syed.private_family_assistant_app.domain.document.model.DocumentType;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

/**
 * DTO for document upload requests.
 */
public record UploadDocumentRequest(
        @NotBlank(message = "File name is required")
        @Size(min = 3, max = 255, message = "File name must be between 3 and 255 characters")
        String fileName,

        @NotBlank(message = "File type is required")
        @Size(max = 50, message = "File type must not exceed 50 characters")
        String fileType,

        @NotNull(message = "Document type is required")
        DocumentType documentType,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,

        Boolean isPublic,

        LocalDateTime expiryDate
) {}
