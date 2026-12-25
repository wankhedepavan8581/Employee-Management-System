package com.ems.dto;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

/*
 * @Builder
 * Allows creating objects by setting fields using method chaining
 * instead of using constructors with many parameters.
 *
 * Example:
 * DepartmentDto.builder()
 * .deptId(11L)
 * .departmentName("IT")
 * .build();
 */
@Builder
public class DepartmentDto {


    /*
     * Department ID.
     *
     * Used when sending existing department details
     * from server to client.
     */
    private Long deptId;


    /*
     * Name of the department.
     *
     * Example:
     * IT
     * HR
     * Finance
     */
    @NotBlank(message = "Department name is required")
    @Size(min = 2, max = 100,
            message = "Department name must be between 2 and 100 characters")
    
    private String departmentName;


    /*
     * Additional information about department.
     *
     * Example:
     * "Handles software development team"
     */
    @Size(max = 300,
            message = "Description cannot exceed 300 characters")
   
    private String description;

}