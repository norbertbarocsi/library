package com.baeldung.library.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.baeldung.library.domain.base.AbstractIdentifiedAndAuditedEntity;

/**
 * Book entity
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Entity
@Table(name = "BOOK")
public class Book extends AbstractIdentifiedAndAuditedEntity {

    /**
     * ISBN code
     */
    @NotNull
    @Size(max = 20)
    @Column(name = "ISBN", nullable = false, length = 20)
    private String isbn;

    /**
     * Book title
     */
    @NotNull
    @Size(max = 255)
    @Column(name = "TITLE", nullable = false)
    private String title;

    /**
     * AuthorBook relations for Authors
     */
    @OneToMany(mappedBy = "book")
    private List<AuthorBook> authorBooks = new ArrayList<>();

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

    public List<AuthorBook> getAuthorBooks() {
        return authorBooks;
    }

    public void setAuthorBooks(List<AuthorBook> authorBooks) {
        this.authorBooks = authorBooks;
    }

}
