package com.baeldung.library.dto.author;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.baeldung.library.domain.enums.OriginCountry;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Author creation request data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorCreateRequest {

    /**
     * Name
     */
    @NotBlank
    @Size(max = 150)
    private String name;

    /**
     * Birth date
     */
    @NotNull
    private LocalDate birthDate;

    /**
     * Origin country
     */
    @NotNull
    private OriginCountry originCountry;

    /**
     * Linked book identifiers
     */
    private List<UUID> bookIds = new ArrayList<>();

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

    public List<UUID> getBookIds() {
        return bookIds;
    }

    public void setBookIds(List<UUID> bookIds) {
        this.bookIds = bookIds;
    }
}
