
package com.challenge.api.exceptions;

import java.util.UUID;

/**
 * ------------------------------------------------------------------------
 * EmployeeNotFoundException
 * ------------------------------------------------------------------------
 * Occurs when requested employee(s) cannot be found with given UUID.
 *
 * APIExceptionHandler will throw a HTTP 409 if this occurs.
 * ------------------------------------------------------------------------
 */

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message) {
        super(message);
    }

    public EmployeeNotFoundException(UUID uuid) {
        super("Employee not found with uuid: " + uuid);
    }
}