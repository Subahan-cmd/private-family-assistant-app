package com.syed.private_family_assistant_app.application.document.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.document.dto.DocumentResponse;
import com.syed.private_family_assistant_app.domain.document.dto.UploadDocumentRequest;

/**
 * Service interface for document management operations.
 */
public interface DocumentService {

    /**
     * Upload a new document.
     */
    DocumentResponse uploadDocument(Long familyId, Long userId, UploadDocumentRequest request, byte[] fileContent);

    /**
     * Get document by ID.
     */
    DocumentResponse getDocumentById(Long documentId);

    /**
     * Get family documents with pagination.
     */
    PaginationResponse<DocumentResponse> getFamilyDocuments(Long familyId, int page, int size);

    /**
     * Delete document.
     */
    void deleteDocument(Long documentId, Long userId);
}

