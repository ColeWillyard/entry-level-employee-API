
package com.challenge.api.dto;

/**
 * ------------------------------------------------------------------------
 * ErrorHandling
 * ------------------------------------------------------------------------
 * API exception handler error envelope
 * ------------------------------------------------------------------------
 */

public class ErrorHandling {

    // error message
    private String message;

    // default constructor
    public ErrorHandling(){}

    public ErrorHandling(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}