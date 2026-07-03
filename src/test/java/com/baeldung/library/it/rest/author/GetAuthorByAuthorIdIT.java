package com.baeldung.library.it.rest.author;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.baeldung.library.dto.author.AuthorWithBooksResponse;
import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.enums.FaultType;

/**
 * IT for getting an author by identifier
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
class GetAuthorByAuthorIdIT extends AbstractAuthorIT {

    @Test
    void shouldReturnAuthorByAuthorId() {
        // given
        String authorId = "11111111-1111-1111-1111-111111111111";

        // when
        AuthorWithBooksResponse response = get(userRequest(), authorUrl(authorId), HttpStatus.OK, AuthorWithBooksResponse.class);

        // then
        Assertions.assertEquals(authorId, response.getId().toString());
        Assertions.assertFalse(response.getBooks().isEmpty());
    }

    @Test
    void shouldReturnNotFoundWhenAuthorDoesNotExist() {
        // given
        String unknownAuthorId = String.valueOf(UUID.randomUUID());

        // when
        ErrorResponse response = get(userRequest(), authorUrl(unknownAuthorId), HttpStatus.NOT_FOUND, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.ENTITY_NOT_FOUND.name(), response.code());
    }
}
