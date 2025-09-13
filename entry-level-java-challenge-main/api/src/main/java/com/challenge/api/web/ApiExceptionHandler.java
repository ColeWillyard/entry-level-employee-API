package com.challenge.api.web;

import com.challenge.api.dto.ErrorHandling;
import com.challenge.api.exceptions.DuplicateEmployeeException;
import com.challenge.api.exceptions.EmployeeNotFoundException;
import com.challenge.api.exceptions.InvalidEmployeeDatesException;
import com.challenge.api.exceptions.InvalidUuidException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.UUID;

/**
 * ------------------------------------------------------------------------
 * ApiExceptionHandler
 * ------------------------------------------------------------------------
 * Global runtime error to HTTP error converter
 *
 * Conversion:
 * {"Error Type": "<Error Message>"}
 *
 * HTTP Error conversion key:
 * 400:
 *      InvalidEmployeeDatesException
 *      InvalidUuidException
 *      MethodArgumentTypeMismatchException
 *      HttpMessageNotReadableException
 *      ConstraintViolationException
 * 409:
 *      DuplicateEmployeeException
 * 404:
 *      EmployeeNotFoundException
 * 500:
 *      FallbackException
 *
 * Client side errors are logged as WARN and 500 errors are logged as ERROR
 * ------------------------------------------------------------------------
 */

@RestControllerAdvice public class ApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    // Termination date violation handler
    @ExceptionHandler(InvalidEmployeeDatesException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandling handleInvalidDates(InvalidEmployeeDatesException ex) {
        log.warn("Invalid dates: {}", ex.getMessage());
        return new ErrorHandling(ex.getMessage());
    }

    // Client provided UUID error handler
    @ExceptionHandler(InvalidUuidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandling handleInvalidUuid(InvalidUuidException ex) {
        log.warn("Invalid UUID: {}", ex.getMessage());
        return new ErrorHandling(ex.getMessage());
    }

    // Malformed UUID error handler
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandling handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        // If the required type was UUID, provide a friendly message.
        if (ex.getRequiredType() == UUID.class) {
            log.warn("Path UUID mismatch: {}", ex.getValue());
            return new ErrorHandling("Invalid UUID: " + ex.getValue());
        }
        log.warn("Type mismatch: {}", ex.getMessage());
        return new ErrorHandling("Invalid request parameter");
    }

    // Invalid input information (date format, etc.) error handler
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandling handleNotReadable(HttpMessageNotReadableException ex) {
        log.warn("Unreadable request body: {}", ex.getMessage());
        return new ErrorHandling("Malformed or unreadable request body");
    }

    // Duplicate employee error handler
    @ExceptionHandler(DuplicateEmployeeException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorHandling handleDuplicate(DuplicateEmployeeException ex) {
        log.warn("Conflict: {}", ex.getMessage());
        return new ErrorHandling(ex.getMessage());
    }

    // Employee not found error handler
    @ExceptionHandler(EmployeeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorHandling handleNotFound(EmployeeNotFoundException ex) {
        log.warn("Not found: {}", ex.getMessage());
        return new ErrorHandling(ex.getMessage());
    }

    // Unexpected server error handler
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorHandling handleGeneric(Exception ex) {
        log.error("Unexpected error", ex);
        return new ErrorHandling("Internal server error");
    }
}