package com.ems.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Employee;
import com.ems.entity.Salary;

@Repository
public interface SalaryRepository extends JpaRepository<Salary, Long> {


    /*
     * Returns all salary records of a particular employee.
     *
     * Example:
     * Pavan -> 2025 Salary, 2026 Salary, 2027 Salary
     */
    List<Salary> findByEmployee(Employee employee);


    /*
     * Returns salary records based on effective date.
     *
     * Example:
     * Find salary changes on a particular date.
     */
    List<Salary> findByEffectiveDate(LocalDate effectiveDate);


    /*
     * Returns salary records between two dates.
     *
     * Example:
     * Find all salary revisions in 2026.
     */
    List<Salary> findByEffectiveDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );


    /*
     * Returns the latest salary record of an employee.
     *
     * Ordered by effective date descending.
     */
    Salary findTopByEmployeeOrderByEffectiveDateDesc(Employee employee);

}