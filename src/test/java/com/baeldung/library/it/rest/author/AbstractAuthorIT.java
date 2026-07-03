package com.baeldung.library.it.rest.author;

import com.baeldung.library.controller.path.LibraryPath;
import com.baeldung.library.it.AbstractIT;

/**
 * Base class for author IT
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
abstract class AbstractAuthorIT extends AbstractIT {

    protected String authorsUrl() {
        return baseUrl() + LibraryPath.AUTHORS;
    }

    protected String authorUrl(String authorId) {
        return authorsUrl() + "/" + authorId;
    }

    protected String authorQueryUrl() {
        return authorsUrl() + LibraryPath.QUERY;
    }
}
