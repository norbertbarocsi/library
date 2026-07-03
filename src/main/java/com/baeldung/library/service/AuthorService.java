package com.baeldung.library.service;

import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import com.baeldung.library.domain.Author;
import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorUpdateRequest;
import com.baeldung.library.dto.author.AuthorWithBooksResponse;
import com.baeldung.library.exception.BusinessException;
import com.baeldung.library.exception.BusinessObjectNotFoundException;
import com.baeldung.library.exception.enums.FaultType;
import com.baeldung.library.mapper.AuthorMapper;
import com.baeldung.library.repository.AuthorBookRepository;
import com.baeldung.library.repository.AuthorRepository;

/**
 * Business operations for managing authors
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Service
public class AuthorService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthorService.class);
    private static final String AUTHOR_ID_CANNOT_BE_NULL_MSG = "authorId cannot be null";

    private final AuthorRepository authorRepository;
    private final AuthorBookRepository authorBookRepository;
    private final AuthorMapper authorMapper;

    public AuthorService(
            AuthorRepository authorRepository,
            AuthorBookRepository authorBookRepository,
            AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorBookRepository = authorBookRepository;
        this.authorMapper = authorMapper;
    }

    /**
     * Finds an author by identifier
     *
     * @param authorId
     *            author identifier
     * @return author response data
     */
    @Transactional(readOnly = true)
    public AuthorWithBooksResponse getAuthorByAuthorId(UUID authorId) {
        Assert.notNull(authorId, AUTHOR_ID_CANNOT_BE_NULL_MSG);
        LOGGER.info("Getting author by authorId: [{}]", authorId);

        Author author = findAuthorWithBooksByAuthorIdOrThrowNotFound(authorId);
        return authorMapper.toResponseWithBooks(author);
    }

    /**
     * Creates a new author
     *
     * @param authorCreateRequest
     *            author creation data
     * @return created author response data
     */
    @Transactional
    public AuthorResponse createAuthor(AuthorCreateRequest authorCreateRequest) {
        Assert.notNull(authorCreateRequest, "authorCreateRequest cannot be null");
        LOGGER.info("Creating a new author");

        validateBirthDate(authorCreateRequest.getBirthDate());

        Author author = new Author();
        fillAuthor(author, authorCreateRequest.getName(), authorCreateRequest.getBirthDate(), authorCreateRequest.getOriginCountry());

        Author savedAuthor = authorRepository.save(author);
        LOGGER.info("Created author with authorId: [{}]", savedAuthor.getId());

        return authorMapper.toResponse(savedAuthor);
    }

    /**
     * Updates an author
     *
     * @param authorId
     *            author identifier
     * @param authorUpdateRequest
     *            author update data
     * @return updated author response data
     */
    @Transactional
    public AuthorResponse updateAuthorByAuthorId(UUID authorId, AuthorUpdateRequest authorUpdateRequest) {
        Assert.notNull(authorId, AUTHOR_ID_CANNOT_BE_NULL_MSG);
        Assert.notNull(authorUpdateRequest, "authorUpdateRequest cannot be null");

        LOGGER.info("Updating author by authorId: [{}]", authorId);

        validateBirthDate(authorUpdateRequest.getBirthDate());

        Author author = findAuthorByAuthorIdOrThrowNotFound(authorId);
        fillAuthor(author, authorUpdateRequest.getName(), authorUpdateRequest.getBirthDate(), authorUpdateRequest.getOriginCountry());
        Author savedAuthor = authorRepository.save(author);

        LOGGER.info("Updated author by authorId: [{}]", savedAuthor.getId());

        return authorMapper.toResponse(savedAuthor);
    }

    /**
     * Deletes an author
     *
     * @param authorId
     *            author identifier
     */
    @Transactional
    public void deleteAuthorByAuthorId(UUID authorId) {
        Assert.notNull(authorId, AUTHOR_ID_CANNOT_BE_NULL_MSG);
        LOGGER.info("Deleting author and relations by authorId: [{}]", authorId);

        Author author = findAuthorByAuthorIdOrThrowNotFound(authorId);
        authorBookRepository.deleteByAuthorId(author.getId());
        authorRepository.delete(author);

        LOGGER.info("Deleted author and relations by authorId: [{}]", author.getId());
    }

    private Author findAuthorByAuthorIdOrThrowNotFound(UUID authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(
                        () -> new BusinessObjectNotFoundException(
                                FaultType.ENTITY_NOT_FOUND,
                                MessageFormat.format("Author not found: [{0}]", authorId)));
    }

    private Author findAuthorWithBooksByAuthorIdOrThrowNotFound(UUID authorId) {
        return authorRepository.findByAuthorIdWithBooks(authorId)
                .orElseThrow(
                        () -> new BusinessObjectNotFoundException(
                                FaultType.ENTITY_NOT_FOUND,
                                MessageFormat.format("Author not found: [{0}]", authorId)));
    }

    private void fillAuthor(Author author, String name, LocalDate birthDate, OriginCountry originCountry) {
        author.setName(name);
        author.setBirthDate(birthDate);
        author.setOriginCountry(originCountry);
    }

    private void validateBirthDate(LocalDate birthDate) {
        if (birthDate != null && birthDate.isAfter(LocalDate.now())) {
            throw new BusinessException(FaultType.BUSINESS_ERROR, MessageFormat.format("Author birth date [{0}] cannot be in the future", birthDate));
        }
    }

}
