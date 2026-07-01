package com.baeldung.library.dto.author;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.book.BookResponse;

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

    /**
     * Books written by the author
     */
    private List<BookResponse> books = new ArrayList<>();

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

    public List<BookResponse> getBooks() {
        return books;
    }

    public void setBooks(List<BookResponse> books) {
        this.books = books;
    }
}
