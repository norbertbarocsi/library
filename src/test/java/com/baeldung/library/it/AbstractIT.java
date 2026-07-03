package com.baeldung.library.it;

import java.text.MessageFormat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;

import com.baeldung.library.config.security.LibrarySecurityProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

/**
 * Base class for IT
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@Tag("integration")
@ActiveProfiles("dev")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class AbstractIT {

    private static final String ADMIN_ROLE = "ADMIN";
    private static final String USER_ROLE = "USER";

    @LocalServerPort
    protected int port;

    @Autowired
    private LibrarySecurityProperties librarySecurityProperties;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUpRestAssured() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        RestAssured.config = RestAssuredConfig.config()
                .objectMapperConfig(
                        ObjectMapperConfig.objectMapperConfig()
                                .jackson2ObjectMapperFactory((type, charset) -> objectMapper));
    }

    protected String baseUrl() {
        return "http://localhost:" + port;
    }

    protected RequestSpecification userRequest() {
        return createRequest(getUserByRole(USER_ROLE));
    }

    protected RequestSpecification adminRequest() {
        return createRequest(getUserByRole(ADMIN_ROLE));
    }

    private RequestSpecification createRequest(LibrarySecurityProperties.User user) {
        return RestAssured.given()
                .auth()
                .preemptive()
                .basic(user.username(), user.password())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    private LibrarySecurityProperties.User getUserByRole(String role) {
        return librarySecurityProperties.users()
                .stream()
                .filter(user -> user.roles().contains(role))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(MessageFormat.format("Missing test user with role: [{0}]", role)));
    }

    protected <T> T get(RequestSpecification request, String url, HttpStatus expectedStatus, Class<T> responseType) {
        ValidatableResponse response = request
                .log()
                .all()
                .when()
                .get(url)
                .then();

        return response
                .log()
                .all()
                .statusCode(expectedStatus.value())
                .extract()
                .as(responseType);
    }

    protected <T> T post(RequestSpecification request, String url, Object body, HttpStatus expectedStatus, Class<T> responseType) {
        return post(request, url, body, expectedStatus)
                .as(responseType);
    }

    protected Response post(RequestSpecification request, String url, Object body, HttpStatus expectedStatus) {
        ValidatableResponse response = request
                .body(body)
                .log()
                .all()
                .when()
                .post(url)
                .then();

        return response
                .log()
                .all()
                .statusCode(expectedStatus.value())
                .extract()
                .response();
    }

    protected <T> T put(RequestSpecification request, String url, Object body, HttpStatus expectedStatus, Class<T> responseType) {
        ValidatableResponse response = request
                .body(body)
                .log()
                .all()
                .when()
                .put(url)
                .then();

        return response
                .log()
                .all()
                .statusCode(expectedStatus.value())
                .extract()
                .as(responseType);
    }

    protected void delete(RequestSpecification request, String url, HttpStatus expectedStatus) {
        ValidatableResponse response = request
                .log()
                .all()
                .when()
                .delete(url)
                .then();

        response.log()
                .all()
                .statusCode(expectedStatus.value());
    }

    protected <T> T delete(RequestSpecification request, String url, HttpStatus expectedStatus, Class<T> responseType) {
        ValidatableResponse response = request
                .log()
                .all()
                .when()
                .delete(url)
                .then();

        return response
                .log()
                .all()
                .statusCode(expectedStatus.value())
                .extract()
                .as(responseType);
    }
}
