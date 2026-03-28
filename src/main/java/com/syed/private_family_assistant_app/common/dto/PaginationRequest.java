package com.syed.private_family_assistant_app.common.dto;

/**
 * Pagination request parameters for list operations.
 */
public record PaginationRequest(
        int page,
        int size,
        String sortBy,
        String sortDirection
) {
    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_SIZE = 20;
    public static final int MAX_SIZE = 100;

    public PaginationRequest {
        if (page < 0) page = DEFAULT_PAGE;
        if (size <= 0 || size > MAX_SIZE) size = DEFAULT_SIZE;
        if (sortDirection == null || sortDirection.isBlank()) sortDirection = "ASC";
    }
}

