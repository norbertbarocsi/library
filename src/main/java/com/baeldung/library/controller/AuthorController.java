package com.baeldung.library.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.baeldung.library.controller.path.LibraryPath;
import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorUpdateRequest;
import com.baeldung.library.service.AuthorService;

import jakarta.validation.Valid;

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

    public AuthorController(final AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * Returns an author by identifier
     *
     * @param libraryId
     *            author identifier
     * @return author response data
    */
    @GetMapping(LibraryPath.LIBRARY_ID)
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public AuthorResponse getAuthorByLibraryId(@PathVariable(LibraryPath.LIBRARY_ID_VARIABLE) UUID libraryId) {
        return authorService.getAuthorByLibraryId(libraryId);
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
        final AuthorResponse response = authorService.createAuthor(request);
        final URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path(LibraryPath.LIBRARY_ID)
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(location).body(response);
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
    @PutMapping(LibraryPath.LIBRARY_ID)
    @PreAuthorize("hasRole('ADMIN')")
    public AuthorResponse putUpdateAuthorByLibraryId(
            @PathVariable(LibraryPath.LIBRARY_ID_VARIABLE) UUID libraryId,
            @Valid @RequestBody AuthorUpdateRequest request) {
        return authorService.updateAuthorByLibraryId(libraryId, request);
    }

    /**
     * Deletes an author
     *
     * @param libraryId
     *            author identifier
     * @return empty response
    */
    @DeleteMapping(LibraryPath.LIBRARY_ID)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAuthorByLibraryId(
            @PathVariable(LibraryPath.LIBRARY_ID_VARIABLE) UUID libraryId) {
        authorService.deleteAuthorByLibraryId(libraryId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Queries authors by filters
     *
     * @param request
     *            author query filters
     * @return author query response list
    */
    @PostMapping(LibraryPath.QUERY)
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public List<AuthorQueryResponse> postQueryAuthors(@Valid @RequestBody AuthorQueryRequest request) {
        return authorService.queryAuthors(request);
    }
}
