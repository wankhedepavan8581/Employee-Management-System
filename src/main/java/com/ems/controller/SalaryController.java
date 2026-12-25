package com.ems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.SalaryDto;
import com.ems.service.SalaryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    /*
     * Create new salary record.
     *
     * POST:
     * /api/salaries
     */
    @PostMapping
    public ResponseEntity<SalaryDto> createSalary(
    		 @Valid
            @RequestBody SalaryDto salaryDto) {

        SalaryDto savedSalary =
                salaryService.createSalary(salaryDto);

        return new ResponseEntity<>(
                savedSalary,
                HttpStatus.CREATED
        );
    }

    /*
     * Get all salary records.
     *
     * GET:
     * /api/salaries
     */
    @GetMapping
    public ResponseEntity<List<SalaryDto>> getAllSalary() {

        return ResponseEntity.ok(
                salaryService.getAllSalary()
        );
    }

    /*
     * Get salary by ID.
     *
     * GET:
     * /api/salaries/{salaryId}
     */
    @GetMapping("/{salaryId}")
    public ResponseEntity<SalaryDto> getSalaryById(
            @PathVariable Long salaryId) {

        return ResponseEntity.ok(
                salaryService.getSalaryById(salaryId)
        );
    }

    /*
     * Get salary history of an employee.
     *
     * GET:
     * /api/salaries/employee/{employeeId}
     */
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<SalaryDto>> getEmployeeSalary(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                salaryService.getEmployeeSalary(employeeId)
        );
    }

    /*
     * Update salary record.
     *
     * PUT:
     * /api/salaries/{salaryId}
     */
    @PutMapping("/{salaryId}")
    public ResponseEntity<SalaryDto> updateSalary(
    		 @Valid
            @PathVariable Long salaryId,
            @RequestBody SalaryDto salaryDto) {

        return ResponseEntity.ok(
                salaryService.updateSalary(
                        salaryId,
                        salaryDto
                )
        );
    }

    /*
     * Delete salary record.
     *
     * DELETE:
     * /api/salaries/{salaryId}
     */
    @DeleteMapping("/{salaryId}")
    public ResponseEntity<String> deleteSalary(
            @PathVariable Long salaryId) {

        salaryService.deleteSalary(salaryId);

        return ResponseEntity.ok(
                "Salary record deleted successfully."
        );
    }

}