package com.ems.exception;

/*
 * Thrown when requested resource
 * is not available in the database.
 *
 * Examples:
 *
 * Employee not found
 * Department not found
 * Project not found
 */
public class ResourceNotFoundException extends RuntimeException {

    /*
     * Constructor
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

}