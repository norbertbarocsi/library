package com.baeldung.library.dto.common;

import java.util.List;

import org.springframework.data.domain.Page;

/**
 * Paged response data
 *
 * @param content
 *            page content
 * @param pageNumber
 *            current page number
 * @param pageSize
 *            current page size
 * @param totalElements
 *            total number of elements
 * @param totalPages
 *            total number of pages
 * @param last
 *            last page marker
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public record PageResponse<T>(List<T> content, int pageNumber, int pageSize, long totalElements, int totalPages, boolean last) {

    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages(), page.isLast());
    }

}
