package com.baeldung.library;

import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.Matchers.emptyIterable;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.baeldung.library.repository.BookRepository;

@SpringBootTest
@ActiveProfiles("dev")
class LibraryApplicationTests {

    @Autowired
    private BookRepository bookRepo;

    @Test
    void contextLoads() {
        //
    }

    @Test
    void persistenceWorks() {
        bookRepo.findAll();
    }

    @Test
    void dataExists() {
        assertThat(bookRepo.findAll(), not(emptyIterable()));
    }

}
