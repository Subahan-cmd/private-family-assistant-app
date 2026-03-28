package com.syed.private_family_assistant_app.domain.document.repository;

import com.syed.private_family_assistant_app.domain.document.model.Document;
import com.syed.private_family_assistant_app.domain.document.model.DocumentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for Document entity.
 */
@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    Page<Document> findByFamilyId(Long familyId, Pageable pageable);

    Page<Document> findByFamilyIdAndDocumentType(Long familyId, DocumentType type, Pageable pageable);

    @Query("SELECT d FROM Document d WHERE d.familyId = ?1 AND d.expiryDate IS NOT NULL AND d.expiryDate < ?2")
    List<Document> findExpiringDocuments(Long familyId, LocalDateTime expiryDate);

    @Query("SELECT COUNT(d) FROM Document d WHERE d.familyId = ?1")
    long countFamilyDocuments(Long familyId);
}
