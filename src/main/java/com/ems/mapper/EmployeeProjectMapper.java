package com.ems.mapper;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.ems.dto.EmployeeProjectDto;
import com.ems.entity.EmployeeProject;


@Component
public class EmployeeProjectMapper {


    /*
     * Converts EmployeeProject Entity to EmployeeProjectDto.
     */
    public EmployeeProjectDto toDto(
            EmployeeProject employeeProject) {


        if(employeeProject == null) {
            return null;
        }


        return EmployeeProjectDto.builder()

                .employeeProjectId(
                        employeeProject.getEmployeeProjectId()
                )


                /*
                 * Convert Employee object into employeeId.
                 */
                .employeeId(
                        employeeProject.getEmployee() != null
                        ? employeeProject.getEmployee().getEmployeeId()
                        : null
                )


                /*
                 * Convert Project object into projectId.
                 */
                .projectId(
                        employeeProject.getProject() != null
                        ? employeeProject.getProject().getProjectId()
                        : null
                )


                .assignedDate(
                        employeeProject.getAssignedDate()
                )


                .releasedDate(
                        employeeProject.getReleasedDate()
                )


                /*
                 * Entity:
                 * roleInProject
                 *
                 * DTO:
                 * projectRole
                 */
                .projectRole(
                        employeeProject.getRoleInProject()
                )


                /*
                 * Entity:
                 * Integer allocationPercent
                 *
                 * DTO:
                 * BigDecimal allocationPercentage
                 */
                .allocationPercentage(
                        employeeProject.getAllocationPercent() != null
                        ? BigDecimal.valueOf(
                                employeeProject.getAllocationPercent()
                          )
                        : null
                )


                .isActive(
                        employeeProject.getIsActive()
                )

                .build();

    }



    /*
     * Converts EmployeeProjectDto to EmployeeProject Entity.
     *
     * Employee and Project relations
     * are handled in Service layer.
     */
    public EmployeeProject toEntity(
            EmployeeProjectDto dto) {


        if(dto == null) {
            return null;
        }


        EmployeeProject employeeProject =
                new EmployeeProject();


        employeeProject.setAssignedDate(
                dto.getAssignedDate()
        );


        employeeProject.setReleasedDate(
                dto.getReleasedDate()
        );


        employeeProject.setRoleInProject(
                dto.getProjectRole()
        );


        employeeProject.setAllocationPercent(
                dto.getAllocationPercentage() != null
                ? dto.getAllocationPercentage().intValue()
                : null
        );


        employeeProject.setIsActive(
                dto.getIsActive()
        );


        return employeeProject;

    }

}