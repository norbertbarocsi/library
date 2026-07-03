package com.baeldung.library.exception;

import com.baeldung.library.exception.enums.FaultType;

/**
 * Exception for business object not found errors.
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
public class BusinessObjectNotFoundException extends BaseException {

    public BusinessObjectNotFoundException(FaultType faultType, String message) {
        super(faultType, message);
    }
}
