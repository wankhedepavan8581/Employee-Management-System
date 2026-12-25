package com.ems.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.SalaryDto;
import com.ems.entity.Employee;
import com.ems.entity.Salary;
import com.ems.exception.BadRequestException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.SalaryMapper;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.SalaryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalaryService {

    private final SalaryRepository salaryRepository;

    private final EmployeeRepository employeeRepository;

    private final SalaryMapper salaryMapper;

    /*
     * Create new salary record.
     */
    public SalaryDto createSalary(
            SalaryDto dto) {

        Employee employee =
                employeeRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        if (dto.getBasicSalary().compareTo(BigDecimal.ZERO) < 0) {

            throw new BadRequestException(
                    "Basic salary cannot be negative."
            );
        }

        Salary salary =
                salaryMapper.toEntity(dto);

        salary.setEmployee(employee);

        BigDecimal bonus =
                dto.getBonus() != null
                        ? dto.getBonus()
                        : BigDecimal.ZERO;

        BigDecimal deduction =
                dto.getDeduction() != null
                        ? dto.getDeduction()
                        : BigDecimal.ZERO;

        BigDecimal netSalary =
                dto.getBasicSalary()
                        .add(bonus)
                        .subtract(deduction);

        salary.setNetSalary(netSalary);

        Salary savedSalary =
                salaryRepository.save(salary);

        return salaryMapper.toDto(savedSalary);
    }

    /*
     * Get all salary records.
     */
    public List<SalaryDto> getAllSalary() {

        return salaryRepository
                .findAll()
                .stream()
                .map(salaryMapper::toDto)
                .toList();
    }

    /*
     * Get salary by ID.
     */
    public SalaryDto getSalaryById(
            Long salaryId) {

        Salary salary =
                salaryRepository
                        .findById(salaryId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Salary not found"
                                )
                        );

        return salaryMapper.toDto(salary);
    }

    /*
     * Get salary history of employee.
     */
    public List<SalaryDto> getEmployeeSalary(
            Long employeeId) {

        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        return salaryRepository
                .findByEmployee(employee)
                .stream()
                .map(salaryMapper::toDto)
                .toList();
    }

    /*
     * Update salary.
     */
    public SalaryDto updateSalary(
            Long salaryId,
            SalaryDto dto) {

        Salary salary =
                salaryRepository
                        .findById(salaryId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Salary not found"
                                )
                        );

        if (dto.getBasicSalary().compareTo(BigDecimal.ZERO) < 0) {

            throw new BadRequestException(
                    "Basic salary cannot be negative."
            );
        }

        salary.setBasicSalary(dto.getBasicSalary());

        salary.setBonus(dto.getBonus());

        salary.setDeductions(dto.getDeduction());

        salary.setEffectiveDate(dto.getEffectiveDate());

        BigDecimal bonus =
                dto.getBonus() != null
                        ? dto.getBonus()
                        : BigDecimal.ZERO;

        BigDecimal deduction =
                dto.getDeduction() != null
                        ? dto.getDeduction()
                        : BigDecimal.ZERO;

        BigDecimal netSalary =
                dto.getBasicSalary()
                        .add(bonus)
                        .subtract(deduction);

        salary.setNetSalary(netSalary);

        Salary updatedSalary =
                salaryRepository.save(salary);

        return salaryMapper.toDto(updatedSalary);
    }

    /*
     * Delete salary.
     */
    public void deleteSalary(
            Long salaryId) {

        Salary salary =
                salaryRepository
                        .findById(salaryId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Salary not found"
                                )
                        );

        salaryRepository.delete(salary);
    }

}