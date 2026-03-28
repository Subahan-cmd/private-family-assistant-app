package com.syed.private_family_assistant_app.application.family.service;

import com.syed.private_family_assistant_app.domain.family.dto.CreateFamilyRequest;
import com.syed.private_family_assistant_app.domain.family.dto.FamilyResponse;

/**
 * Service interface for family management operations.
 */
public interface FamilyService {

    /**
     * Create a new family.
     */
    FamilyResponse createFamily(Long ownerId, CreateFamilyRequest request);

    /**
     * Get family by ID.
     */
    FamilyResponse getFamilyById(Long familyId);

    /**
     * Get family by owner ID.
     */
    FamilyResponse getFamilyByOwnerId(Long ownerId);

    /**
     * Update family information.
     */
    FamilyResponse updateFamily(Long familyId, Long userId, CreateFamilyRequest request);

    /**
     * Delete family.
     */
    void deleteFamily(Long familyId, Long userId);
}

