package com.ems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.entity.Role;
import com.ems.enums.EmployeeStatus;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    Optional<Employee> findByEmployeeCode(String employeeCode);


    Optional<Employee> findByEmail(String email);


    Optional<Employee> findByMobileNumber(String mobileNumber);


    boolean existsByEmployeeCode(String employeeCode);


    boolean existsByEmail(String email);


    boolean existsByMobileNumber(String mobileNumber);


    List<Employee> findByDepartment(Department department);


    List<Employee> findByRole(Role role);


    List<Employee> findByStatus(EmployeeStatus status);



    /*
     * Fetch employees with salary details.
     *
     * Used for Employee list page
     * where salary needs to be displayed.
     */
    @Query("""
            SELECT DISTINCT e
            FROM Employee e
            LEFT JOIN FETCH e.salaries
            LEFT JOIN FETCH e.department
            LEFT JOIN FETCH e.role
            LEFT JOIN FETCH e.address
            """)
    List<Employee> findAllEmployeesWithSalary();


}