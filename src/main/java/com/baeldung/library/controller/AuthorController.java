package com.baeldung.library.controller;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baeldung.library.controller.path.LibraryPath;
import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorUpdateRequest;
import com.baeldung.library.dto.author.AuthorWithBooksResponse;
import com.baeldung.library.dto.common.PageResponse;
import com.baeldung.library.service.AuthorQueryService;
import com.baeldung.library.service.AuthorService;

/**
 * REST controller for author operations
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@RestController
@RequestMapping(LibraryPath.AUTHORS)
public class AuthorController {

    private final AuthorService authorService;
    private final AuthorQueryService authorQueryService;

    public AuthorController(AuthorService authorService, AuthorQueryService authorQueryService) {
        this.authorService = authorService;
        this.authorQueryService = authorQueryService;
    }

    /**
     * Returns an author by identifier
     *
     * @param authorId
     *            author identifier
     * @return author response data
     */
    @GetMapping(LibraryPath.AUTHOR_ID)
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<AuthorWithBooksResponse> getAuthorByAuthorId(@PathVariable UUID authorId) {
        return ResponseEntity.ok(authorService.getAuthorByAuthorId(authorId));
    }

    /**
     * Creates a new author
     *
     * @param request
     *            author creation data
     * @return created author response data
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AuthorResponse> postCreateAuthor(@Valid @RequestBody AuthorCreateRequest request) {
        AuthorResponse authorResponse = authorService.createAuthor(request);
        return ResponseEntity.ok(authorResponse);
    }

    /**
     * Updates an author
     *
     * @param authorId
     *            author identifier
     * @param request
     *            author update data
     * @return updated author response data
     */
    @PutMapping(LibraryPath.AUTHOR_ID)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AuthorResponse> putUpdateAuthorByAuthorId(@PathVariable UUID authorId, @Valid @RequestBody AuthorUpdateRequest request) {
        AuthorResponse authorResponse = authorService.updateAuthorByAuthorId(authorId, request);
        return ResponseEntity.ok(authorResponse);
    }

    /**
     * Deletes an author
     *
     * @param authorId
     *            author identifier
     * @return empty response
     */
    @DeleteMapping(LibraryPath.AUTHOR_ID)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAuthorByAuthorId(@PathVariable UUID authorId) {
        authorService.deleteAuthorByAuthorId(authorId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Queries authors by filters
     *
     * @param request
     *            author query filters
     * @return paged author query response data
     */
    @PostMapping(LibraryPath.QUERY)
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PageResponse<AuthorQueryResponse>> postQueryAuthors(@Valid @RequestBody AuthorQueryRequest request) {
        Page<AuthorQueryResponse> response = authorQueryService.queryAuthors(request);
        return ResponseEntity.ok(PageResponse.from(response));
    }
}
