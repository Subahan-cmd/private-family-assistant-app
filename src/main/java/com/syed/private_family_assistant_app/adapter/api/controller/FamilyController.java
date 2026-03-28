package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.family.service.FamilyService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.domain.family.dto.CreateFamilyRequest;
import com.syed.private_family_assistant_app.domain.family.dto.FamilyResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for family management endpoints.
 */
@RestController
@RequestMapping("/v1/families")
@RequiredArgsConstructor
@Tag(name = "Family Management", description = "Family management and member operations")
@SecurityRequirement(name = "bearer-jwt")
public class FamilyController {

    private final FamilyService familyService;

    /**
     * Create a new family.
     */
    @PostMapping
    @Operation(summary = "Create family", description = "Create a new family unit")
    public ResponseEntity<ApiResponse<FamilyResponse>> createFamily(
            @Valid @RequestBody CreateFamilyRequest request,
            Authentication authentication) {
        UserDetails user = (UserDetails) authentication.getPrincipal();
        // In a real scenario, extract user ID from authentication
        FamilyResponse response = familyService.createFamily(1L, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Family created successfully", response));
    }

    /**
     * Get family by ID.
     */
    @GetMapping("/{familyId}")
    @Operation(summary = "Get family by ID", description = "Retrieve family details by ID")
    public ResponseEntity<ApiResponse<FamilyResponse>> getFamilyById(@PathVariable Long familyId) {
        FamilyResponse response = familyService.getFamilyById(familyId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Update family information.
     */
    @PutMapping("/{familyId}")
    @Operation(summary = "Update family", description = "Update family information (owner only)")
    public ResponseEntity<ApiResponse<FamilyResponse>> updateFamily(
            @PathVariable Long familyId,
            @Valid @RequestBody CreateFamilyRequest request,
            Authentication authentication) {
        UserDetails user = (UserDetails) authentication.getPrincipal();
        FamilyResponse response = familyService.updateFamily(familyId, 1L, request);
        return ResponseEntity.ok(ApiResponse.success("Family updated successfully", response));
    }

    /**
     * Delete family.
     */
    @DeleteMapping("/{familyId}")
    @Operation(summary = "Delete family", description = "Delete family (owner only)")
    public ResponseEntity<ApiResponse<?>> deleteFamily(
            @PathVariable Long familyId,
            Authentication authentication) {
        UserDetails user = (UserDetails) authentication.getPrincipal();
        familyService.deleteFamily(familyId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Family deleted successfully", null));
    }
}

