package com.syed.private_family_assistant_app.application.family.service;

import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.common.exception.UnauthorizedException;
import com.syed.private_family_assistant_app.domain.family.dto.CreateFamilyRequest;
import com.syed.private_family_assistant_app.domain.family.dto.FamilyResponse;
import com.syed.private_family_assistant_app.domain.family.model.Family;
import com.syed.private_family_assistant_app.domain.family.repository.FamilyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Family service implementation for managing family operations.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class FamilyServiceImpl implements FamilyService {

    private final FamilyRepository familyRepository;

    @Override
    public FamilyResponse createFamily(Long ownerId, CreateFamilyRequest request) {
        log.info("Creating family for owner: {}", ownerId);

        Family family = Family.builder()
                .name(request.name())
                .description(request.description())
                .ownerId(ownerId)
                .address(request.address())
                .phoneNumber(request.phoneNumber())
                .status(Family.FamilyStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .memberCount(1)
                .build();

        Family savedFamily = familyRepository.save(family);
        log.info("Family created with ID: {}", savedFamily.getId());

        return toFamilyResponse(savedFamily);
    }

    @Override
    @Transactional(readOnly = true)
    public FamilyResponse getFamilyById(Long familyId) {
        log.debug("Fetching family with ID: {}", familyId);

        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new ResourceNotFoundException("Family", String.valueOf(familyId)));

        return toFamilyResponse(family);
    }

    @Override
    @Transactional(readOnly = true)
    public FamilyResponse getFamilyByOwnerId(Long ownerId) {
        log.debug("Fetching family for owner: {}", ownerId);

        Family family = familyRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Family", "owner: " + ownerId));

        return toFamilyResponse(family);
    }

    @Override
    public FamilyResponse updateFamily(Long familyId, Long userId, CreateFamilyRequest request) {
        log.info("Updating family: {} by user: {}", familyId, userId);

        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new ResourceNotFoundException("Family", String.valueOf(familyId)));

        // Verify user is the family owner
        if (!family.getOwnerId().equals(userId)) {
            throw new UnauthorizedException("Only family owner can update family information");
        }

        family.updateBasicInfo(
                request.name(),
                request.description(),
                request.address(),
                request.phoneNumber()
        );

        familyRepository.save(family);
        log.info("Family updated: {}", familyId);

        return toFamilyResponse(family);
    }

    @Override
    public void deleteFamily(Long familyId, Long userId) {
        log.info("Deleting family: {} by user: {}", familyId, userId);

        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new ResourceNotFoundException("Family", String.valueOf(familyId)));

        // Verify user is the family owner
        if (!family.getOwnerId().equals(userId)) {
            throw new UnauthorizedException("Only family owner can delete family");
        }

        familyRepository.deleteById(familyId);
        log.info("Family deleted: {}", familyId);
    }

    private FamilyResponse toFamilyResponse(Family family) {
        return new FamilyResponse(
                family.getId(),
                family.getName(),
                family.getDescription(),
                family.getOwnerId(),
                family.getAddress(),
                family.getPhoneNumber(),
                family.getStatus().getDisplayName(),
                family.getMemberCount(),
                family.getImageUrl(),
                family.getCreatedAt(),
                family.getUpdatedAt()
        );
    }
}

