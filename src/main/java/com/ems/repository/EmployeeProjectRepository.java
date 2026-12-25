package com.ems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Employee;
import com.ems.entity.EmployeeProject;
import com.ems.entity.Project;

@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, Long> {


    /*
     * Returns all projects assigned to a particular employee.
     *
     * Example:
     * Pavan -> EMS Project, Banking Project
     */
    List<EmployeeProject> findByEmployee(Employee employee);


    /*
     * Returns all employees assigned to a particular project.
     *
     * Example:
     * EMS Project -> Pavan, Rahul, Amit
     */
    List<EmployeeProject> findByProject(Project project);


    /*
     * Finds a specific employee-project assignment.
     *
     * Checks:
     * Employee + Project combination
     *
     * Example:
     * Is Pavan already assigned to EMS Project?
     */
    Optional<EmployeeProject> findByEmployeeAndProject(
            Employee employee,
            Project project
    );


    /*
     * Returns all active project assignments.
     *
     * Used to find currently working employees on projects.
     */
    List<EmployeeProject> findByIsActive(Boolean isActive);

}