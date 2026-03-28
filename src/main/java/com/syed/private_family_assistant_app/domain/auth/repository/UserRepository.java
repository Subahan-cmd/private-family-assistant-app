package com.syed.private_family_assistant_app.domain.auth.repository;

import com.syed.private_family_assistant_app.domain.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for User entity with custom query methods.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    @Query("SELECT u FROM User u WHERE u.familyId = ?1 AND u.enabled = true")
    java.util.List<User> findActiveFamilyMembers(Long familyId);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}

