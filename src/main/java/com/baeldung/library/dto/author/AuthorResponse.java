package com.baeldung.library.dto.author;

import java.time.LocalDate;
import java.util.UUID;

import com.baeldung.library.domain.enums.OriginCountry;

/**
 * Author response data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorResponse {

    /**
     * Unique identifier
     */
    private UUID id;

    /**
     * Name
     */
    private String name;

    /**
     * Birth date
     */
    private LocalDate birthDate;

    /**
     * Origin country
     */
    private OriginCountry originCountry;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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
}
