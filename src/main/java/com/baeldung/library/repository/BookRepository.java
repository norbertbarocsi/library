package com.baeldung.library.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baeldung.library.domain.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {
}
