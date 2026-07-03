package com.baeldung.library.controller.advice;

import java.time.OffsetDateTime;
import java.util.Locale;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.baeldung.library.dto.error.ErrorResponse;
import com.baeldung.library.exception.BadRequestException;
import com.baeldung.library.exception.BaseException;
import com.baeldung.library.exception.BusinessException;
import com.baeldung.library.exception.BusinessObjectNotFoundException;
import com.baeldung.library.exception.TechnicalException;
import com.baeldung.library.exception.enums.FaultType;

/**
 * Handles REST exceptions
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@RestControllerAdvice
public class RestExceptionHandler {

    private final MessageSource messageSource;

    public RestExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException exception, HttpServletRequest request,
            Locale locale) {
        return buildResponse(HttpStatus.BAD_REQUEST, FaultType.VALIDATION_ERROR, request, locale);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException exception, HttpServletRequest request, Locale locale) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception, request, locale);
    }

    @ExceptionHandler(BusinessObjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBusinessObjectNotFoundException(BusinessObjectNotFoundException exception, HttpServletRequest request,
            Locale locale) {
        return buildResponse(HttpStatus.NOT_FOUND, exception, request, locale);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException exception, HttpServletRequest request, Locale locale) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, exception, request, locale);
    }

    @ExceptionHandler(TechnicalException.class)
    public ResponseEntity<ErrorResponse> handleTechnicalException(TechnicalException exception, HttpServletRequest request, Locale locale) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, exception, request, locale);
    }

    @ExceptionHandler(value = { AuthorizationDeniedException.class, AccessDeniedException.class })
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(RuntimeException exception, HttpServletRequest request, Locale locale) {
        return buildResponse(HttpStatus.FORBIDDEN, FaultType.FORBIDDEN, request, locale);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception, HttpServletRequest request, Locale locale) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, FaultType.TECHNICAL_ERROR, request, locale);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, BaseException exception, HttpServletRequest request, Locale locale) {
        return buildResponse(status, exception.getFaultType(), exception.getMessage(), request, locale);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, FaultType faultType, HttpServletRequest request, Locale locale) {
        return buildResponse(status, faultType, null, request, locale);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, FaultType faultType, String detail, HttpServletRequest request,
            Locale locale) {
        String message = messageSource.getMessage(faultType.getMessageKey(), null, locale);
        return buildResponse(status, faultType.name(), message, detail, request);
    }

    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String code, String message, String detail, HttpServletRequest request) {
        ErrorResponse response = new ErrorResponse(
                code,
                message,
                detail,
                request.getRequestURI(),
                OffsetDateTime.now());

        return ResponseEntity.status(status).body(response);
    }
}
