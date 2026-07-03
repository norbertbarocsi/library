package com.baeldung.library.it.rest.author;

import java.time.LocalDate;
import java.time.Month;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.author.AuthorCreateRequest;
import com.baeldung.library.dto.author.AuthorResponse;
import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.enums.FaultType;

/**
 * IT for creating an author
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
class PostCreateAuthorIT extends AbstractAuthorIT {

    @Test
    void shouldCreateAuthor() {
        // given
        AuthorCreateRequest request = createRequest();

        // when
        AuthorResponse response = post(adminRequest(), authorsUrl(), request, HttpStatus.OK, AuthorResponse.class);

        // then
        Assertions.assertNotNull(response.getId());
        Assertions.assertEquals(request.getName(), response.getName());
    }

    @Test
    void shouldReturnBadRequestWhenNameIsMissing() {
        // given
        AuthorCreateRequest request = createRequest();
        request.setName(null);

        // when
        ErrorResponse response = post(adminRequest(), authorsUrl(), request, HttpStatus.BAD_REQUEST, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.VALIDATION_ERROR.name(), response.code());
    }

    @Test
    void shouldReturnUnprocessableEntityWhenBirthDateIsInTheFuture() {
        // given
        AuthorCreateRequest request = createRequest();
        request.setBirthDate(LocalDate.now().plusDays(1));

        // when
        ErrorResponse response = post(adminRequest(), authorsUrl(), request, HttpStatus.UNPROCESSABLE_ENTITY, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.BUSINESS_ERROR.name(), response.code());
    }

    @Test
    void shouldReturnForbiddenWhenUserCreatesAuthor() {
        // given
        AuthorCreateRequest request = createRequest();

        // when
        ErrorResponse response = post(userRequest(), authorsUrl(), request, HttpStatus.FORBIDDEN, ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.FORBIDDEN.name(), response.code());
    }

    private AuthorCreateRequest createRequest() {
        AuthorCreateRequest request = new AuthorCreateRequest();
        request.setName("Teszt Elek");
        request.setBirthDate(LocalDate.of(1980, Month.MAY, 10));
        request.setOriginCountry(OriginCountry.HUNGARY);
        return request;
    }
}
