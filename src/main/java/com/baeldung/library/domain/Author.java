package com.baeldung.library.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.baeldung.library.domain.base.AbstractIdentifiedAndAuditedEntity;
import com.baeldung.library.domain.enums.OriginCountry;

/**
 * Author entity
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Entity
@Table(name = "AUTHOR")
public class Author extends AbstractIdentifiedAndAuditedEntity {

    /**
     * Name
     */
    @NotNull
    @Size(max = 150)
    @Column(name = "NAME", nullable = false, length = 150)
    private String name;

    /**
     * Birthdate
     */
    @NotNull
    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    /**
     * Origin country
     */
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ORIGIN_COUNTRY")
    private OriginCountry originCountry;

    /**
     * AuthorBook relations for Books
     */
    @OneToMany(mappedBy = "author")
    private List<AuthorBook> authorBooks = new ArrayList<>();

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

    public List<AuthorBook> getAuthorBooks() {
        return authorBooks;
    }

    public void setAuthorBooks(List<AuthorBook> authorBooks) {
        this.authorBooks = authorBooks;
    }

}
