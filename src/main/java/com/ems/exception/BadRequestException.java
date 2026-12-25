package com.ems.exception;

/*
 * Thrown when the client sends
 * invalid business data.
 *
 * Examples:
 *
 * End date before start date
 * Negative salary
 * Invalid allocation percentage
 * Invalid leave duration
 */
public class BadRequestException extends RuntimeException {

    /*
     * Constructor
     */
    public BadRequestException(String message) {
        super(message);
    }

}