package com.baeldung.library.repository.projection;

import java.time.LocalDate;
import java.util.UUID;

import com.baeldung.library.domain.enums.OriginCountry;

/**
 * Author with calculated book count
 *
 * @param authorId
 *            author identifier
 * @param name
 *            author name
 * @param birthDate
 *            author birthdate
 * @param originCountry
 *            author origin country
 * @param bookCount
 *            calculated book count
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public record AuthorQueryResult(
        UUID authorId,
        String name,
        LocalDate birthDate,
        OriginCountry originCountry,
        Long bookCount) {
}
