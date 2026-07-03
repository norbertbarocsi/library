package com.baeldung.library.exception.enums;

/**
 * Fault types
 * 
 * @author norbert.barocsi
 * @since 0.1.0
 */
public enum FaultType {

    /**
     * Request validation error
     */
    VALIDATION_ERROR("fault.validation-error"),

    /**
     * Invalid request error
     */
    BAD_REQUEST("fault.bad-request"),

    /**
     * Entity not found error
     */
    ENTITY_NOT_FOUND("fault.entity-not-found"),

    /**
     * Business rule error
     */
    BUSINESS_ERROR("fault.business-error"),

    /**
     * Authentication error
     */
    UNAUTHORIZED("fault.unauthorized"),

    /**
     * Authorization error
     */
    FORBIDDEN("fault.forbidden"),

    /**
     * Technical error
     */
    TECHNICAL_ERROR("fault.technical-error");

    private final String messageKey;

    FaultType(String messageKey) {
        this.messageKey = messageKey;
    }

    public String getMessageKey() {
        return messageKey;
    }

}
