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
@Builder
public class RoleDto {


    /*
     * Role ID.
     *
     * Used when sending existing role details
     * from server to client.
     */
    private Long roleId;


    /*
     * Name of the role.
     *
     * Example:
     * ADMIN
     * HR
     * MANAGER
     * EMPLOYEE
     */
    @NotBlank(message = "Role name is required")
    @Size(min = 2, max = 50,
            message = "Role name must be between 2 and 50 characters")
    
    private String roleName;


    /*
     * Additional information about the role.
     *
     * Example:
     * "Responsible for managing employees"
     */
    @Size(max = 300,
            message = "Description cannot exceed 300 characters")
    private String description;

}