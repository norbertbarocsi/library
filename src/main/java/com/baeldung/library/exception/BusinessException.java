package com.baeldung.library.exception;

import com.baeldung.library.exception.enums.FaultType;

/**
 * Exception for business errors.
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class BusinessException extends BaseException {

    public BusinessException(FaultType faultType, String message) {
        super(faultType, message);
    }

    public BusinessException(FaultType faultType, String message, Throwable cause) {
        super(faultType, message, cause);
    }

}
