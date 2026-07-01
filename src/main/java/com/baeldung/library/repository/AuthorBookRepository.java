package com.baeldung.library.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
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
}
