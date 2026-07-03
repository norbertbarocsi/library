package com.baeldung.library.it.rest.author;

import java.time.LocalDate;
import java.time.Month;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.author.AuthorUpdateRequest;
import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.enums.FaultType;

/**
 * IT for updating an author
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
class PutUpdateAuthorByAuthorIdIT extends AbstractAuthorIT {

    private static final String EXISTING_AUTHOR_ID = "11111111-1111-1111-1111-111111111111";

    @Test
    void shouldUpdateAuthorByAuthorId() {
        // given
        AuthorUpdateRequest request = createRequest();

        // when
        AuthorResponse response = put(adminRequest(), authorUrl(EXISTING_AUTHOR_ID), request, HttpStatus.OK, AuthorResponse.class);

        // then
        Assertions.assertEquals(EXISTING_AUTHOR_ID, response.getId().toString());
        Assertions.assertEquals(request.getName(), response.getName());
    }

    @Test
    void shouldReturnNotFoundWhenAuthorDoesNotExist() {
        // given
        AuthorUpdateRequest request = createRequest();
        String unknownAuthorId = String.valueOf(UUID.randomUUID());

        // when
        ErrorResponse response = put(adminRequest(), authorUrl(unknownAuthorId), request, HttpStatus.NOT_FOUND, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.ENTITY_NOT_FOUND.name(), response.code());
    }

    @Test
    void shouldReturnBadRequestWhenNameIsMissing() {
        // given
        AuthorUpdateRequest request = createRequest();
        request.setName(null);

        // when
        ErrorResponse response = put(adminRequest(), authorUrl(EXISTING_AUTHOR_ID), request, HttpStatus.BAD_REQUEST, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.VALIDATION_ERROR.name(), response.code());
    }

    @Test
    void shouldReturnUnprocessableEntityWhenBirthDateIsInTheFuture() {
        // given
        AuthorUpdateRequest request = createRequest();
        request.setBirthDate(LocalDate.now().plusDays(1));

        // when
        ErrorResponse response = put(adminRequest(), authorUrl(EXISTING_AUTHOR_ID), request, HttpStatus.UNPROCESSABLE_ENTITY, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.BUSINESS_ERROR.name(), response.code());
    }

    @Test
    void shouldReturnForbiddenWhenUserUpdatesAuthor() {
        // given
        AuthorUpdateRequest request = createRequest();

        // when
        ErrorResponse response = put(userRequest(), authorUrl(EXISTING_AUTHOR_ID), request, HttpStatus.FORBIDDEN, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.FORBIDDEN.name(), response.code());
    }

    private AuthorUpdateRequest createRequest() {
        AuthorUpdateRequest request = new AuthorUpdateRequest();
        request.setName("Elek Test");
        request.setBirthDate(LocalDate.of(1981, Month.FEBRUARY, 2));
        request.setOriginCountry(OriginCountry.AUSTRIA);
        return request;
    }
}
