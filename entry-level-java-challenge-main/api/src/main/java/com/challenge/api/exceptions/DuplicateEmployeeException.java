
package com.challenge.api.exceptions;

/**
 * ------------------------------------------------------------------------
 * DuplicateEmployeeException
 * ------------------------------------------------------------------------
 * Occurs when an attempt to create an employee with invalid fields (duplicate email/uuid, etc.)
 *
 * APIExceptionHandler will throw a HTTP 409 if this occurs.
 * ------------------------------------------------------------------------
 */

public class DuplicateEmployeeException extends RuntimeException {

    public DuplicateEmployeeException(String message) {
        super(message);
    }

    public DuplicateEmployeeException(String message, Throwable cause) {
        super(message, cause);
    }

    public static DuplicateEmployeeException emailExists(String email) {
        return new DuplicateEmployeeException("Email already registered to another Employee: " + email);
    }

    public static DuplicateEmployeeException uuidExists(String uuid) {
        return new DuplicateEmployeeException("UUID already registered to another Employee: " + uuid);
    }
}