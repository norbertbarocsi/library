package com.baeldung.library.controller.path;

/**
 * API path constants
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public final class LibraryPath {

    /**
     * API root path
     */
    public static final String API = "/api";

    /**
     * Author resource path
     */
    public static final String AUTHORS = API + "/authors";

    /**
     * Library identifier path variable name
     */
    public static final String AUTHOR_ID_VARIABLE = "authorId";

    /**
     * Library identifier path segment
     */
    public static final String AUTHOR_ID = "/{" + AUTHOR_ID_VARIABLE + "}";

    /**
     * Query action path
     */
    public static final String QUERY = "/query";

    private LibraryPath() {
    }
}
