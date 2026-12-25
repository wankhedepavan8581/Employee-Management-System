package com.ems.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.PayrollDto;
import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import com.ems.entity.Salary;
import com.ems.enums.PayrollStatus;
import com.ems.exception.BadRequestException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.PayrollMapper;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.PayrollRepository;
import com.ems.repository.SalaryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final PayrollRepository payrollRepository;

    private final EmployeeRepository employeeRepository;

    private final SalaryRepository salaryRepository;

    private final PayrollMapper payrollMapper;

    /*
     * Generate payroll.
     */
    public PayrollDto generatePayroll(
            PayrollDto dto) {

        Employee employee =
                employeeRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        if (payrollRepository.existsByEmployeeAndPayrollMonthAndPayrollYear(
                employee,
                dto.getPayrollMonth(),
                dto.getPayrollYear())) {

            throw new BadRequestException(
                    "Payroll already generated for this month."
            );
        }

        Salary salary =
                salaryRepository
                        .findTopByEmployeeOrderByEffectiveDateDesc(employee);

        if (salary == null) {

            throw new ResourceNotFoundException(
                    "Salary record not found"
            );
        }

        Payroll payroll =
                payrollMapper.toEntity(dto);

        payroll.setEmployee(employee);

        payroll.setBasicSalary(
                salary.getBasicSalary()
        );

        BigDecimal bonus =
                salary.getBonus() != null
                        ? salary.getBonus()
                        : BigDecimal.ZERO;

        payroll.setBonus(
                bonus
        );

        BigDecimal deductions =
                salary.getDeductions() != null
                        ? salary.getDeductions()
                        : BigDecimal.ZERO;

        payroll.setDeductions(
                deductions
        );

        BigDecimal grossSalary =
                salary.getBasicSalary()
                        .add(bonus);

        payroll.setGrossSalary(
                grossSalary
        );

        BigDecimal netSalary =
                grossSalary.subtract(
                        deductions
                );

        payroll.setNetSalary(
                netSalary
        );

        payroll.setGeneratedDate(
                LocalDate.now()
        );

        payroll.setPaymentStatus(
                PayrollStatus.PENDING
        );

        Payroll savedPayroll =
                payrollRepository.save(payroll);

        return payrollMapper.toDto(savedPayroll);
    }

    /*
     * Get all payroll records.
     */
    public List<PayrollDto> getAllPayrolls() {

        return payrollRepository
                .findAll()
                .stream()
                .map(payrollMapper::toDto)
                .toList();
    }

    /*
     * Get payroll by ID.
     */
    public PayrollDto getPayrollById(
            Long payrollId) {

        Payroll payroll =
                payrollRepository
                        .findById(payrollId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Payroll not found"
                                )
                        );

        return payrollMapper.toDto(payroll);
    }

    /*
     * Get payroll history of employee.
     */
    public List<PayrollDto> getEmployeePayroll(
            Long employeeId) {

        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        return payrollRepository
                .findByEmployee(employee)
                .stream()
                .map(payrollMapper::toDto)
                .toList();
    }

    /*
     * Delete payroll.
     */
    public void deletePayroll(
            Long payrollId) {

        Payroll payroll =
                payrollRepository
                        .findById(payrollId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Payroll not found"
                                )
                        );

        payrollRepository.delete(payroll);
    }

}