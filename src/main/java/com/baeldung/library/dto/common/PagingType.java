package com.baeldung.library.dto.common;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Paging type
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class PagingType {

    /**
     * Page number
     */
    @NotNull
    @PositiveOrZero
    private Integer pageNumber;

    /**
     * Page size
     */
    @NotNull
    @Positive
    @Max(100)
    private Integer pageSize;

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
