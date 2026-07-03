package com.baeldung.library.mapper;

import org.springframework.stereotype.Component;

import com.baeldung.library.domain.Book;
import com.baeldung.library.dto.book.BookResponse;
import com.baeldung.library.repository.projection.AuthorBookQueryResult;

/**
 * Maps book domain objects to DTOs
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Component
public class BookMapper {

    /**
     * Maps a book entity to response data
     *
     * @param book
     *            book entity
     * @return book response data
     */
    public BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setIsbn(book.getIsbn());
        response.setTitle(book.getTitle());
        return response;
    }

    /**
     * Maps author-book query data to response data
     *
     * @param book
     *            author-book query data
     * @return book response data
     */
    public BookResponse toResponse(AuthorBookQueryResult book) {
        BookResponse response = new BookResponse();
        response.setId(book.bookId());
        response.setIsbn(book.isbn());
        response.setTitle(book.title());
        return response;
    }
}
