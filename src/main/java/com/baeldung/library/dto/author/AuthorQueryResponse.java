package com.baeldung.library.dto.author;

/**
 * Author query response data
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class AuthorQueryResponse extends AuthorResponse {

    /**
     * Number of books written by the author
     */
    private long bookCount;

    public long getBookCount() {
        return bookCount;
    }

    public void setBookCount(long bookCount) {
        this.bookCount = bookCount;
    }
}
