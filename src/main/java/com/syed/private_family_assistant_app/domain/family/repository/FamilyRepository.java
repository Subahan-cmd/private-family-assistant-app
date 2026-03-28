package com.syed.private_family_assistant_app.domain.family.repository;

import com.syed.private_family_assistant_app.domain.family.model.Family;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Family entity.
 */
@Repository
public interface FamilyRepository extends JpaRepository<Family, Long> {

    Optional<Family> findByOwnerId(Long ownerId);

    @Query("SELECT f FROM Family f WHERE f.ownerId = ?1 AND f.status = 'ACTIVE'")
    Optional<Family> findActiveByOwnerId(Long ownerId);

    @Query("SELECT f FROM Family f WHERE f.status = ?1")
    List<Family> findByStatus(Family.FamilyStatus status);

    boolean existsByOwnerIdAndId(Long ownerId, Long familyId);
}

