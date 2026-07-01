package com.baeldung.library.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorUpdateRequest;

/**
 * Business operations for managing authors
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Service
public class AuthorService {

    /**
     * Finds an author by identifier
     *
     * @param libraryId
     *            author identifier
     * @return author response data
     */
    public AuthorResponse getAuthorByLibraryId(UUID libraryId) {
        throw new UnsupportedOperationException("Author service is not implemented yet");
    }

    /**
     * Creates a new author
     *
     * @param request
     *            author creation data
     * @return created author response data
     */
    public AuthorResponse createAuthor(AuthorCreateRequest request) {
        throw new UnsupportedOperationException("Author service is not implemented yet");
    }

    /**
     * Updates an author
     *
     * @param libraryId
     *            author identifier
     * @param request
     *            author update data
     * @return updated author response data
     */
    public AuthorResponse updateAuthorByLibraryId(UUID libraryId, AuthorUpdateRequest request) {
        throw new UnsupportedOperationException("Author service is not implemented yet");
    }

    /**
     * Deletes an author
     *
     * @param libraryId
     *            author identifier
     */
    public void deleteAuthorByLibraryId(UUID libraryId) {
        throw new UnsupportedOperationException("Author service is not implemented yet");
    }

    /**
     * Queries authors
     *
     * @param request
     *            author query filters
     * @return author query response list
     */
    public List<AuthorQueryResponse> queryAuthors(AuthorQueryRequest request) {
        throw new UnsupportedOperationException("Author service is not implemented yet");
    }
}
