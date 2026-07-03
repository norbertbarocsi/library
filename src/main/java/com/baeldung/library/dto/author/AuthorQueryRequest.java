package com.baeldung.library.dto.author;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.common.PagingType;

/**
 * Author query request data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorQueryRequest {

    /**
     * Name filter
     */
    @Size(max = 150)
    private String name;

    /**
     * Birth date filter
     */
    private LocalDate birthDate;

    /**
     * Origin country filter
     */
    private OriginCountry originCountry;

    /**
     * Min book count
     */
    @PositiveOrZero
    private Integer minBookCount;

    /**
     * Max book count
     */
    @PositiveOrZero
    private Integer maxBookCount;

    /**
     * Paging data
     */
    @Valid
    @NotNull
    private PagingType pagingType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public OriginCountry getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(OriginCountry originCountry) {
        this.originCountry = originCountry;
    }

    public Integer getMinBookCount() {
        return minBookCount;
    }

    public void setMinBookCount(Integer minBookCount) {
        this.minBookCount = minBookCount;
    }

    public Integer getMaxBookCount() {
        return maxBookCount;
    }

    public void setMaxBookCount(Integer maxBookCount) {
        this.maxBookCount = maxBookCount;
    }

    public PagingType getPagingType() {
        return pagingType;
    }

    public void setPagingType(PagingType pagingType) {
        this.pagingType = pagingType;
    }
}
