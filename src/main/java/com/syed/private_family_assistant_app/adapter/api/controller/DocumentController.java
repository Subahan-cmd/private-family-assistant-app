package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.document.service.DocumentService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.document.dto.DocumentResponse;
import com.syed.private_family_assistant_app.domain.document.dto.UploadDocumentRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * REST Controller for document management endpoints.
 */
@RestController
@RequestMapping("/v1/documents")
@RequiredArgsConstructor
@Tag(name = "Document Management", description = "Family document storage and management")
@SecurityRequirement(name = "bearer-jwt")
public class DocumentController {

    private final DocumentService documentService;

    /**
     * Upload a document.
     */
    @PostMapping("/upload")
    @Operation(summary = "Upload document", description = "Upload a family document")
    public ResponseEntity<ApiResponse<DocumentResponse>> uploadDocument(
            @RequestParam Long familyId,
            @RequestParam("file") MultipartFile file,
            @Valid @ModelAttribute UploadDocumentRequest request,
            Authentication authentication) throws IOException {
        DocumentResponse response = documentService.uploadDocument(
                familyId, 1L, request, file.getBytes());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Document uploaded successfully", response));
    }

    /**
     * Get document by ID.
     */
    @GetMapping("/{documentId}")
    @Operation(summary = "Get document", description = "Retrieve document details")
    public ResponseEntity<ApiResponse<DocumentResponse>> getDocumentById(@PathVariable Long documentId) {
        DocumentResponse response = documentService.getDocumentById(documentId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get family documents.
     */
    @GetMapping
    @Operation(summary = "List documents", description = "Get family documents with pagination")
    public ResponseEntity<ApiResponse<PaginationResponse<DocumentResponse>>> getFamilyDocuments(
            @RequestParam Long familyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PaginationResponse<DocumentResponse> response = documentService.getFamilyDocuments(familyId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Delete document.
     */
    @DeleteMapping("/{documentId}")
    @Operation(summary = "Delete document", description = "Delete a document")
    public ResponseEntity<ApiResponse<?>> deleteDocument(
            @PathVariable Long documentId,
            Authentication authentication) {
        documentService.deleteDocument(documentId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Document deleted successfully", null));
    }
}

