package com.baeldung.library.exception;

import com.baeldung.library.exception.enums.FaultType;

/**
 * Base exception for all application exceptions.
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public abstract class BaseException extends RuntimeException {

    private final FaultType faultType;

    protected BaseException(FaultType faultType, String message) {
        super(message);
        this.faultType = faultType;
    }

    protected BaseException(FaultType faultType, String message, Throwable cause) {
        super(message, cause);
        this.faultType = faultType;
    }

    public FaultType getFaultType() {
        return faultType;
    }
}
