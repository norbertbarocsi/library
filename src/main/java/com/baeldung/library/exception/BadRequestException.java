package com.baeldung.library.exception;

import com.baeldung.library.exception.enums.FaultType;

/**
 * Exception for bad / invalid requests.
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class BadRequestException extends BaseException {

    public BadRequestException(FaultType faultType, String message) {
        super(faultType, message);
    }

    public BadRequestException(FaultType faultType, String message, Throwable cause) {
        super(faultType, message, cause);
    }

}
