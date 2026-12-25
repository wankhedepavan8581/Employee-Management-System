package com.ems.exception;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiError {

    /*
     * Time when exception occurred.
     */
    private LocalDateTime timestamp;

    /*
     * HTTP Status Code.
     *
     * Example:
     * 400
     * 404
     * 409
     * 500
     */
    private int status;

    /*
     * Error Name.
     *
     * Example:
     * BAD_REQUEST
     * NOT_FOUND
     */
    private String error;

    /*
     * Detailed Error Message.
     */
    private String message;

    /*
     * Requested URL.
     */
    private String path;

    /*
     * Validation Errors.
     *
     * Key   -> Field Name
     * Value -> Validation Message
     */
    private Map<String, String> validationErrors;

}