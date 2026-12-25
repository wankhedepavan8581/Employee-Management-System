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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.EmployeeRequestDto;
import com.ems.dto.EmployeeResponseDto;
import com.ems.dto.PageResponseDto;
import com.ems.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {



    private final EmployeeService employeeService;




    /*
     * Create new Employee.
     *
     * POST:
     * /api/employees
     */
    @PostMapping
    public ResponseEntity<EmployeeResponseDto> createEmployee(
            @Valid @RequestBody EmployeeRequestDto employeeDto) {


        EmployeeResponseDto savedEmployee =
                employeeService.createEmployee(employeeDto);


        return new ResponseEntity<>(
                savedEmployee,
                HttpStatus.CREATED
        );

    }





    /*
     * Get all Employees.
     *
     * GET:
     * /api/employees
     */
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees(){


        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );

    }





    /*
     * Get Employees with Pagination and Sorting.
     *
     * GET:
     *
     * /api/employees/page
     *
     * Example:
     *
     * /api/employees/page?page=0&size=5&sortBy=firstName&direction=asc
     */
    @GetMapping("/page")
    public ResponseEntity<PageResponseDto<EmployeeResponseDto>> 
    getEmployeesWithPagination(


            @RequestParam(defaultValue = "0")
            int page,


            @RequestParam(defaultValue = "10")
            int size,


            @RequestParam(defaultValue = "employeeId")
            String sortBy,


            @RequestParam(defaultValue = "asc")
            String direction

    ) {


        return ResponseEntity.ok(

                employeeService.getEmployeesWithPagination(
                        page,
                        size,
                        sortBy,
                        direction
                )

        );

    }





    /*
     * Get Employee by ID.
     *
     * GET:
     * /api/employees/{employeeId}
     */
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(
            @PathVariable Long employeeId) {


        return ResponseEntity.ok(
                employeeService.getEmployeeById(employeeId)
        );

    }





    /*
     * Update Employee.
     *
     * PUT:
     * /api/employees/{employeeId}
     */
    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(
            @PathVariable Long employeeId,
            @Valid @RequestBody EmployeeRequestDto employeeDto) {


        return ResponseEntity.ok(
                employeeService.updateEmployee(
                        employeeId,
                        employeeDto
                )
        );

    }





    /*
     * Delete Employee.
     *
     * DELETE:
     * /api/employees/{employeeId}
     */
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long employeeId) {


        employeeService.deleteEmployee(employeeId);


        return ResponseEntity.ok(
                "Employee deleted successfully"
        );

    }





    /*
     * Get Employees by Department.
     *
     * GET:
     * /api/employees/department/{deptId}
     */
    @GetMapping("/department/{deptId}")
    public ResponseEntity<List<EmployeeResponseDto>> getEmployeesByDepartment(
            @PathVariable Long deptId) {


        return ResponseEntity.ok(
                employeeService
                .getEmployeesByDepartment(deptId)
        );

    }





    /*
     * Get Employees by Role.
     *
     * GET:
     * /api/employees/role/{roleId}
     */
    @GetMapping("/role/{roleId}")
    public ResponseEntity<List<EmployeeResponseDto>> getEmployeesByRole(
            @PathVariable Long roleId) {


        return ResponseEntity.ok(
                employeeService
                .getEmployeesByRole(roleId)
        );

    }


}