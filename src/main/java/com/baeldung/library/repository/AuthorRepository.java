package com.baeldung.library.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.baeldung.library.domain.Author;

/**
 * Repository for author
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, UUID> {

    /**
     * Finds an author with book data by identifier
     *
     * @param authorId
     *            author identifier
     * @return author with book data
     */
    @EntityGraph(attributePaths = { "authorBooks", "authorBooks.book" })
    @Query("select author from Author author where author.id = ?1")
    Optional<Author> findByAuthorIdWithBooks(UUID authorId);
}
