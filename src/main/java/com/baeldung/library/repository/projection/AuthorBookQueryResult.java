package com.baeldung.library.repository.projection;

import java.util.UUID;

/**
 * Book data linked to an author query result
 *
 * @param authorId
 *            author identifier
 * @param bookId
 *            book identifier
 * @param isbn
 *            book ISBN code
 * @param title
 *            book title
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public record AuthorBookQueryResult(UUID authorId, UUID bookId, String isbn, String title) {

}
