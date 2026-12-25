package com.ems.exception;

/*
 * Thrown when attempting to create
 * a resource that already exists.
 *
 * Examples:
 *
 * Email already exists
 * Department name already exists
 * Employee code already exists
 * Role name already exists
 */
public class DuplicateResourceException extends RuntimeException {

    /*
     * Constructor
     */
    public DuplicateResourceException(String message) {
        super(message);
    }

}