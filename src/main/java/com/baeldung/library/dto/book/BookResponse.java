package com.baeldung.library.dto.book;

import java.util.UUID;

/**
 * Book response data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class BookResponse {

    /**
     * Unique identifier
     */
    private UUID id;

    /**
     * ISBN code
     */
    private String isbn;

    /**
     * Book title
     */
    private String title;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
