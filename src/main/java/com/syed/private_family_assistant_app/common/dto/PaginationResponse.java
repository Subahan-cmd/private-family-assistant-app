package com.syed.private_family_assistant_app.common.dto;

import java.util.List;

/**
 * Standard paginated response wrapper.
 */
public record PaginationResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean hasNext,
        boolean hasPrevious
) {
    public static <T> PaginationResponse<T> of(
            List<T> content,
            int page,
            int size,
            long totalElements) {
        int totalPages = (int) Math.ceil((double) totalElements / size);
        return new PaginationResponse<>(
                content,
                page,
                size,
                totalElements,
                totalPages,
                page < totalPages - 1,
                page > 0
        );
    }
}

