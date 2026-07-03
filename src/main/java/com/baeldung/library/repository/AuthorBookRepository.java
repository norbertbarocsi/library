package com.baeldung.library.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.baeldung.library.domain.AuthorBook;

/**
 * Repository for author-book relations
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Repository
public interface AuthorBookRepository extends JpaRepository<AuthorBook, UUID> {

    /**
     * Deletes relations by author identifier
     *
     * @param authorId
     *            author identifier
     */
    @Modifying
    @Query("delete from AuthorBook authorBook where authorBook.author.id = ?1")
    void deleteByAuthorId(UUID authorId);

}
