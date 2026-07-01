package com.baeldung.library.mapper;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import com.baeldung.library.domain.Author;
import com.baeldung.library.domain.AuthorBook;
import com.baeldung.library.domain.Book;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.book.BookResponse;

/**
 * Maps author domain objects to DTOs
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Component
public class AuthorMapper {

    /**
     * Maps an author entity to response data
     *
     * @param author
     *            author entity
     * @return author response data
     */
    public AuthorResponse toResponse(final Author author) {
        final AuthorResponse response = new AuthorResponse();
        fillAuthorResponse(response, author);
        return response;
    }

    /**
     * Maps an author entity to query response data
     *
     * @param author
     *            author entity
     * @return author query response data
     */
    public AuthorQueryResponse toQueryResponse(final Author author) {
        final AuthorQueryResponse response = new AuthorQueryResponse();
        fillAuthorResponse(response, author);
        response.setBookCount(response.getBooks().size());
        return response;
    }

    private void fillAuthorResponse(final AuthorResponse response, final Author author) {
        response.setId(author.getId());
        response.setName(author.getName());
        response.setBirthDate(author.getBirthDate());
        response.setOriginCountry(author.getOriginCountry());
        response.setBooks(toBookResponses(author.getAuthorBooks()));
    }

    private List<BookResponse> toBookResponses(final List<AuthorBook> authorBooks) {
        if (authorBooks == null) {
            return Collections.emptyList();
        }
        return authorBooks.stream()
                .map(AuthorBook::getBook)
                .filter(Objects::nonNull)
                .map(this::toBookResponse)
                .toList();
    }

    private BookResponse toBookResponse(final Book book) {
        final BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setIsbn(book.getIsbn());
        response.setTitle(book.getTitle());
        return response;
    }
}
