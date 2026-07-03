package com.baeldung.library.dto.author;

import java.util.ArrayList;
import java.util.List;

import com.baeldung.library.dto.book.BookResponse;

/**
 * Author response data with books
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorWithBooksResponse extends AuthorResponse {

    /**
     * Books written by the author
     */
    private List<BookResponse> books = new ArrayList<>();

    public List<BookResponse> getBooks() {
        return books;
    }

    public void setBooks(List<BookResponse> books) {
        this.books = books;
    }
}
