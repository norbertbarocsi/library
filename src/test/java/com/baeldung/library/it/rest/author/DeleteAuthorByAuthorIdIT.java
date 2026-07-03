package com.baeldung.library.it.rest.author;

import java.time.LocalDate;
import java.time.Month;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.enums.FaultType;

/**
 * IT for deleting an author
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
class DeleteAuthorByAuthorIdIT extends AbstractAuthorIT {

    private static final String EXISTING_AUTHOR_ID = "11111111-1111-1111-1111-111111111111";

    @Test
    void shouldDeleteAuthorByAuthorId() {
        // given
        AuthorResponse createResponse = post(adminRequest(), authorsUrl(), createRequest(), HttpStatus.OK, AuthorResponse.class);
        String authorId = createResponse.getId().toString();

        // when
        delete(adminRequest(), authorUrl(authorId), HttpStatus.NO_CONTENT);
    }

    @Test
    void shouldReturnNotFoundWhenAuthorDoesNotExist() {
        // given
        String unknownAuthorId = String.valueOf(UUID.randomUUID());

        // when
        ErrorResponse response = delete(adminRequest(), authorUrl(unknownAuthorId), HttpStatus.NOT_FOUND, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.ENTITY_NOT_FOUND.name(), response.code());
    }

    @Test
    void shouldReturnForbiddenWhenUserDeletesAuthor() {
        // given

        // when
        ErrorResponse response = delete(userRequest(), authorUrl(EXISTING_AUTHOR_ID), HttpStatus.FORBIDDEN, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.FORBIDDEN.name(), response.code());
    }

    private AuthorCreateRequest createRequest() {
        AuthorCreateRequest request = new AuthorCreateRequest();
        request.setName("Delete Teszt Elek");
        request.setBirthDate(LocalDate.of(1975, Month.JANUARY, 15));
        request.setOriginCountry(OriginCountry.HUNGARY);
        return request;
    }
}
