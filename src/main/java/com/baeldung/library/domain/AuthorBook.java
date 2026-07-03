package com.baeldung.library.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import com.baeldung.library.domain.base.AbstractIdentifiedAndAuditedEntity;

/**
 * Author - Book link entity
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Entity
@Table(name = "AUTHOR_BOOK", uniqueConstraints = @UniqueConstraint(columnNames = { "AUTHOR_ID", "BOOK_ID" }))
public class AuthorBook extends AbstractIdentifiedAndAuditedEntity {

    /**
     * Linked author
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID", nullable = false)
    private Author author;

    /**
     * Linked book
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BOOK_ID", nullable = false)
    private Book book;

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
