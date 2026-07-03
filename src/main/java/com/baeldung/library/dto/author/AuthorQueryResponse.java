package com.baeldung.library.dto.author;

/**
 * Author query response data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorQueryResponse extends AuthorWithBooksResponse {

    /**
     * Number of books written by the author
     */
    private Integer bookCount;

    public Integer getBookCount() {
        return bookCount;
    }

    public void setBookCount(Integer bookCount) {
        this.bookCount = bookCount;
    }
}
