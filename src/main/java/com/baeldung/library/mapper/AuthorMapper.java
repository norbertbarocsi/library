package com.baeldung.library.mapper;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import com.baeldung.library.domain.Author;
import com.baeldung.library.domain.AuthorBook;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorWithBooksResponse;
import com.baeldung.library.dto.book.BookResponse;
import com.baeldung.library.repository.projection.AuthorBookQueryResult;
import com.baeldung.library.repository.projection.AuthorQueryResult;

/**
 * Maps author domain objects to DTOs
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Component
public class AuthorMapper {

    private final BookMapper bookMapper;

    public AuthorMapper(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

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
     * Maps an author entity to response data with books
     *
     * @param author
     *            author entity
     * @return author response data with books
     */
    public AuthorWithBooksResponse toResponseWithBooks(final Author author) {
        final AuthorWithBooksResponse response = new AuthorWithBooksResponse();
        fillAuthorResponse(response, author);
        response.setBooks(toBookResponses(author.getAuthorBooks()));
        return response;
    }

    /**
     * Maps author query data to response data
     *
     * @param author
     *            author query data
     * @param books
     *            author book query data
     * @return author query response data
     */
    public AuthorQueryResponse toQueryResponse(AuthorQueryResult author, List<AuthorBookQueryResult> books) {
        AuthorQueryResponse response = new AuthorQueryResponse();
        response.setId(author.authorId());
        response.setName(author.name());
        response.setBirthDate(author.birthDate());
        response.setOriginCountry(author.originCountry());
        response.setBooks(toBookResponsesFromQuery(books));
        response.setBookCount(Math.toIntExact(author.bookCount()));
        return response;
    }

    private void fillAuthorResponse(final AuthorResponse response, final Author author) {
        response.setId(author.getId());
        response.setName(author.getName());
        response.setBirthDate(author.getBirthDate());
        response.setOriginCountry(author.getOriginCountry());
    }

    private List<BookResponse> toBookResponses(final List<AuthorBook> authorBooks) {
        if (authorBooks == null) {
            return Collections.emptyList();
        }
        return authorBooks.stream().map(AuthorBook::getBook).filter(Objects::nonNull).map(bookMapper::toResponse).toList();
    }

    private List<BookResponse> toBookResponsesFromQuery(List<AuthorBookQueryResult> books) {
        if (books == null) {
            return Collections.emptyList();
        }
        return books.stream().map(bookMapper::toResponse).toList();
    }
}
