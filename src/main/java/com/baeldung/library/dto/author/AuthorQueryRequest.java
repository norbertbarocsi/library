package com.baeldung.library.dto.author;

import java.time.LocalDate;

import com.baeldung.library.domain.enums.OriginCountry;

import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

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
     * Book count filter
     */
    @PositiveOrZero
    private Integer bookCount;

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

    public Integer getBookCount() {
        return bookCount;
    }

    public void setBookCount(Integer bookCount) {
        this.bookCount = bookCount;
    }
}
