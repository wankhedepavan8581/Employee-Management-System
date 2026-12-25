package com.ems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Employee;
import com.ems.entity.Payroll;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    /*
     * Returns all payroll records
     * of a particular employee.
     */
    List<Payroll> findByEmployee(Employee employee);

    /*
     * Checks whether payroll is already generated
     * for the employee in a particular month and year.
     */
    boolean existsByEmployeeAndPayrollMonthAndPayrollYear(
            Employee employee,
            String payrollMonth,
            Integer payrollYear
    );

}