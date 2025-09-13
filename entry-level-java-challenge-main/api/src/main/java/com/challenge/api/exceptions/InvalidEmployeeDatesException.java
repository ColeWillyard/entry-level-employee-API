
package com.challenge.api.exceptions;

import java.time.Instant;

/**
 * ------------------------------------------------------------------------
 * InvalidEmployeeDatesException
 * ------------------------------------------------------------------------
 * Occurs when provided an invalid hire/termination date (termination >= hire)
 *
 * APIExceptionHandler will throw an HTTP 400 if this occurs.
 * ------------------------------------------------------------------------
 */

public class InvalidEmployeeDatesException extends RuntimeException {

    public InvalidEmployeeDatesException(String message) {
        super(message);
    }

    public static InvalidEmployeeDatesException terminationBeforeHire (
            Instant hireDate, Instant terminationDate) {
        return new InvalidEmployeeDatesException(
                "Contract termination date must occur after hire date (hire date: " + hireDate + ", termination date: " + terminationDate + ")");
    }
}