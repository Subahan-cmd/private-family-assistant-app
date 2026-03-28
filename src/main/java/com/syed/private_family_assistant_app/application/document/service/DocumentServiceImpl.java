package com.syed.private_family_assistant_app.application.document.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.document.dto.DocumentResponse;
import com.syed.private_family_assistant_app.domain.document.dto.UploadDocumentRequest;
import com.syed.private_family_assistant_app.domain.document.model.Document;
import com.syed.private_family_assistant_app.domain.document.repository.DocumentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Document service implementation for managing family documents.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

    @Override
    public DocumentResponse uploadDocument(Long familyId, Long userId, UploadDocumentRequest request, byte[] fileContent) {
        log.info("Uploading document for family: {}", familyId);

        // In production, save file to S3 or similar storage service
        String filePath = "documents/" + familyId + "/" + request.fileName();

        Document document = Document.builder()
                .familyId(familyId)
                .fileName(request.fileName())
                .fileType(request.fileType())
                .fileSize((long) fileContent.length)
                .documentType(request.documentType())
                .filePath(filePath)
                .uploadedBy(userId)
                .uploadedAt(LocalDateTime.now())
                .description(request.description())
                .isPublic(request.isPublic() != null && request.isPublic())
                .expiryDate(request.expiryDate())
                .build();

        Document savedDocument = documentRepository.save(document);
        log.info("Document uploaded with ID: {}", savedDocument.getId());

        return toDocumentResponse(savedDocument);
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentResponse getDocumentById(Long documentId) {
        log.debug("Fetching document: {}", documentId);

        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Document", String.valueOf(documentId)));

        return toDocumentResponse(document);
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<DocumentResponse> getFamilyDocuments(Long familyId, int page, int size) {
        log.debug("Fetching documents for family: {} (page: {}, size: {})", familyId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Document> documentPage = documentRepository.findByFamilyId(familyId, pageable);

        return PaginationResponse.of(
                documentPage.stream().map(this::toDocumentResponse).toList(),
                page,
                size,
                documentPage.getTotalElements()
        );
    }

    @Override
    public void deleteDocument(Long documentId, Long userId) {
        log.info("Deleting document: {} by user: {}", documentId, userId);

        @SuppressWarnings("unused")
		Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Document", String.valueOf(documentId)));

        documentRepository.deleteById(documentId);
        log.info("Document deleted: {}", documentId);
    }

    private DocumentResponse toDocumentResponse(Document document) {
        return new DocumentResponse(
                document.getId(),
                document.getFamilyId(),
                document.getFileName(),
                document.getFileType(),
                document.getFileSize(),
                document.getDocumentType().getDisplayName(),
                document.getUploadedBy(),
                document.getUploadedAt(),
                document.getDescription(),
                document.getIsPublic(),
                document.getExpiryDate()
        );
    }
}

