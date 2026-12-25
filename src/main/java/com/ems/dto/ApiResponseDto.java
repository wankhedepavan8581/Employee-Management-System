package com.ems.dto;

import java.time.LocalDateTime;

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
public class ApiResponseDto {


    /*
     * Indicates whether API request was successful.
     *
     * true  -> operation completed successfully
     * false -> operation failed
     */
    private boolean success;


    /*
     * Human-readable response message.
     *
     * Example:
     * "Employee created successfully"
     */
    private String message;


    /*
     * Actual response data.
     *
     * It can contain:
     *
     * EmployeeDto
     * DepartmentDto
     * List<EmployeeDto>
     *
     */
    private Object data;


    /*
     * Time when response was generated.
     */
    private LocalDateTime timestamp;

}