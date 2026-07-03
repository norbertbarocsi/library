package com.baeldung.library.it.rest.author;

import java.time.LocalDate;
import java.time.Month;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.baeldung.library.domain.enums.OriginCountry;
import com.baeldung.library.dto.author.AuthorQueryRequest;
import com.baeldung.library.dto.author.AuthorQueryResponse;
import com.baeldung.library.dto.common.PageResponse;
import com.baeldung.library.dto.common.PagingType;
import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.enums.FaultType;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;

/**
 * IT for querying authors
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
class PostQueryAuthorsIT extends AbstractAuthorIT {

    @Test
    void shouldReturnAuthorsWhenFilteringByAuthorDataAndBookCount() {
        // given
        AuthorQueryRequest request = createRequest();
        request.setName("Stefan");
        request.setBirthDate(LocalDate.of(1881, Month.NOVEMBER, 28));
        request.setOriginCountry(OriginCountry.AUSTRIA);

        // when
        Response response = postQueryAuthors(request, HttpStatus.OK);
        PageResponse<AuthorQueryResponse> responseBody = response.as(new TypeRef<>() {
        });

        // then
        Assertions.assertEquals(1, responseBody.totalElements());
        Assertions.assertEquals(1, responseBody.content().getFirst().getBookCount());
    }

    @Test
    void shouldReturnPagedAuthors() {
        // given
        AuthorQueryRequest request = createRequest();
        request.setMinBookCount(null);
        request.setMaxBookCount(null);
        request.getPagingType().setPageSize(2);

        // when
        Response response = postQueryAuthors(request, HttpStatus.OK);
        PageResponse<AuthorQueryResponse> responseBody = response.as(new TypeRef<>() {
        });

        // then
        Assertions.assertEquals(2, responseBody.pageSize());
        Assertions.assertEquals(2, responseBody.content().size());
    }

    @Test
    void shouldReturnBadRequestWhenPagingIsMissing() {
        // given
        AuthorQueryRequest request = new AuthorQueryRequest();

        // when
        Response response = postQueryAuthors(request, HttpStatus.BAD_REQUEST);
        ErrorResponse responseBody = response.as(ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.VALIDATION_ERROR.name(), responseBody.code());
    }

    @Test
    void shouldReturnBadRequestWhenMinBookCountIsGreaterThanMaxBookCount() {
        // given
        AuthorQueryRequest request = createRequest();
        request.setMinBookCount(2);
        request.setMaxBookCount(1);

        // when
        Response response = postQueryAuthors(request, HttpStatus.BAD_REQUEST);
        ErrorResponse responseBody = response.as(ErrorResponse.class);

        // then
        Assertions.assertEquals(FaultType.BAD_REQUEST.name(), responseBody.code());
    }

    private Response postQueryAuthors(AuthorQueryRequest request, HttpStatus expectedStatus) {
        return post(userRequest(), authorQueryUrl(), request, expectedStatus);
    }

    private AuthorQueryRequest createRequest() {
        AuthorQueryRequest request = new AuthorQueryRequest();
        request.setMinBookCount(1);
        request.setMaxBookCount(1);
        request.setPagingType(createPagingType());
        return request;
    }

    private PagingType createPagingType() {
        PagingType pagingType = new PagingType();
        pagingType.setPageNumber(0);
        pagingType.setPageSize(10);
        return pagingType;
    }
}
