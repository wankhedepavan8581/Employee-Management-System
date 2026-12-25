package com.ems.service;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ems.dto.EmployeeProjectDto;
import com.ems.entity.Employee;
import com.ems.entity.EmployeeProject;
import com.ems.entity.Project;
import com.ems.exception.DuplicateResourceException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.EmployeeProjectMapper;
import com.ems.repository.EmployeeProjectRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeProjectService {


    private final EmployeeProjectRepository employeeProjectRepository;

    private final EmployeeRepository employeeRepository;

    private final ProjectRepository projectRepository;

    private final EmployeeProjectMapper employeeProjectMapper;




    /*
     * Assign employee to project
     */
    public EmployeeProjectDto assignEmployeeToProject(
            EmployeeProjectDto dto) {


        Employee employee =
                employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Employee not found with id : "
                        + dto.getEmployeeId()
                    )
                );



        Project project =
                projectRepository.findById(dto.getProjectId())
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Project not found with id : "
                        + dto.getProjectId()
                    )
                );



        /*
         * Prevent duplicate employee-project assignment.
         */
        employeeProjectRepository
                .findByEmployeeAndProject(employee, project)
                .ifPresent(existing -> {

                    throw new DuplicateResourceException(
                            "Employee is already assigned to this project"
                    );

                });



        EmployeeProject employeeProject =
                employeeProjectMapper.toEntity(dto);



        employeeProject.setEmployee(employee);

        employeeProject.setProject(project);



        EmployeeProject savedAssignment =
                employeeProjectRepository.save(employeeProject);



        return employeeProjectMapper.toDto(savedAssignment);

    }





    /*
     * Get all assignments
     */
    public List<EmployeeProjectDto> getAllAssignments(){


        return employeeProjectRepository.findAll()
                .stream()
                .map(employeeProjectMapper::toDto)
                .toList();

    }





    /*
     * Get assignment by ID
     */
    public EmployeeProjectDto getAssignmentById(
            Long employeeProjectId){


        EmployeeProject employeeProject =
                employeeProjectRepository.findById(employeeProjectId)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Assignment not found with id : "
                        + employeeProjectId
                    )
                );



        return employeeProjectMapper.toDto(employeeProject);

    }






    /*
     * Update assignment
     */
    public EmployeeProjectDto updateAssignment(
            Long employeeProjectId,
            EmployeeProjectDto dto){



        EmployeeProject employeeProject =
                employeeProjectRepository.findById(employeeProjectId)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Assignment not found with id : "
                        + employeeProjectId
                    )
                );





        if(dto.getEmployeeId()!=null){

            Employee employee =
                    employeeRepository.findById(dto.getEmployeeId())
                    .orElseThrow(
                        () -> new ResourceNotFoundException(
                            "Employee not found"
                        )
                    );

            employeeProject.setEmployee(employee);
        }





        if(dto.getProjectId()!=null){

            Project project =
                    projectRepository.findById(dto.getProjectId())
                    .orElseThrow(
                        () -> new ResourceNotFoundException(
                            "Project not found"
                        )
                    );

            employeeProject.setProject(project);
        }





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





        EmployeeProject updatedAssignment =
                employeeProjectRepository.save(employeeProject);



        return employeeProjectMapper.toDto(updatedAssignment);

    }








    /*
     * Delete assignment
     */
    public void deleteAssignment(
            Long employeeProjectId){



        EmployeeProject employeeProject =
                employeeProjectRepository.findById(employeeProjectId)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Assignment not found with id : "
                        + employeeProjectId
                    )
                );



        employeeProjectRepository.delete(employeeProject);

    }


}