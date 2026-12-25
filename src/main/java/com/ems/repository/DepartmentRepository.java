package com.ems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByDepartmentName(String departmentName);

    /*
     * Checks whether a Department with the given department name exists.
     *
     * Returns:
     * true  -> if the department exists.
     * false -> if the department does not exist.
     *
     * Used to prevent duplicate department names before saving a new department.
     */
    boolean existsByDepartmentName(String departmentName);

}