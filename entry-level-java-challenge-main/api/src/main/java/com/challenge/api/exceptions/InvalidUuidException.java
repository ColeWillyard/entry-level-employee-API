package com.challenge.api.exceptions;

/**
 * ------------------------------------------------------------------------
 * InvalidUuidException
 * ------------------------------------------------------------------------
 * Occurs when client provided an invalid UUID (incorrect format).
 *
 * APIExceptionHandler will throw a HTTP 400 if this occurs.
 * ------------------------------------------------------------------------
 */

public class InvalidUuidException extends RuntimeException {

    public InvalidUuidException(String message) {
        super(message);
    }

    public InvalidUuidException(String message, Throwable cause) {
        super(message, cause);
    }

    public static InvalidUuidException malformed(String uuid) {
        return new InvalidUuidException("Invalid UUID: " + uuid);
    }
}