package com.baeldung.library.exception;

import com.baeldung.library.exception.enums.FaultType;

/**
 * Exception for technical errors.
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class TechnicalException extends BaseException {

    public TechnicalException(FaultType faultType, String message) {
        super(faultType, message);
    }

    public TechnicalException(FaultType faultType, String message, Throwable cause) {
        super(faultType, message, cause);
    }
}
