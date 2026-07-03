package com.baeldung.library.dto.error;

import java.time.OffsetDateTime;

/**
 * REST error response data
 *
 * @param code
 *            code
 * @param message
 *            message
 * @param detail
 *            detail
 * @param path
 *            path
 * @param timestamp
 *            timestamp
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public record ErrorResponse(String code, String message, String detail, String path, OffsetDateTime timestamp) {
}
