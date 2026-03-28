package com.syed.private_family_assistant_app.domain.family.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO for family creation requests.
 */
public record CreateFamilyRequest(
        @NotBlank(message = "Family name is required")
        @Size(min = 2, max = 255, message = "Family name must be between 2 and 255 characters")
        String name,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @Size(max = 500, message = "Address must not exceed 500 characters")
        String address,

        @Size(max = 20, message = "Phone number must not exceed 20 characters")
        String phoneNumber
) {}

