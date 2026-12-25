package com.ems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ems.dto.PayrollDto;
import com.ems.service.PayrollService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payrolls")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    /*
     * Generate payroll.
     */
    @PostMapping
    public ResponseEntity<PayrollDto> generatePayroll(
            @Valid @RequestBody PayrollDto dto) {

        PayrollDto payroll =
                payrollService.generatePayroll(dto);

        return new ResponseEntity<>(
                payroll,
                HttpStatus.CREATED
        );
    }

    /*
     * Get all payroll records.
     */
    @GetMapping
    public ResponseEntity<List<PayrollDto>> getAllPayrolls() {

        List<PayrollDto> payrolls =
                payrollService.getAllPayrolls();

        return ResponseEntity.ok(payrolls);
    }

    /*
     * Get payroll by ID.
     */
    @GetMapping("/{payrollId}")
    public ResponseEntity<PayrollDto> getPayrollById(
            @PathVariable Long payrollId) {

        PayrollDto payroll =
                payrollService.getPayrollById(payrollId);

        return ResponseEntity.ok(payroll);
    }

    /*
     * Get payroll history of employee.
     */
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PayrollDto>> getEmployeePayroll(
            @PathVariable Long employeeId) {

        List<PayrollDto> payrolls =
                payrollService.getEmployeePayroll(employeeId);

        return ResponseEntity.ok(payrolls);
    }

    /*
     * Delete payroll.
     */
    @DeleteMapping("/{payrollId}")
    public ResponseEntity<String> deletePayroll(
            @PathVariable Long payrollId) {

        payrollService.deletePayroll(payrollId);

        return ResponseEntity.ok(
                "Payroll deleted successfully."
        );
    }

}