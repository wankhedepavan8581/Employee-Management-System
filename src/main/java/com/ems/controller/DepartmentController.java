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

import com.ems.dto.DepartmentDto;
import com.ems.service.DepartmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {



    private final DepartmentService departmentService;



    /*
     * Create new Department.
     *
     * Request:
     *
     * POST /api/departments
     *
     * Body:
     *
     * {
     *   "departmentName":"IT",
     *   "description":"Software Development Team"
     * }
     */
    @PostMapping
    public ResponseEntity<DepartmentDto> createDepartment(
            @Valid @RequestBody DepartmentDto departmentDto) {


        DepartmentDto savedDepartment =
                departmentService.createDepartment(departmentDto);



        return new ResponseEntity<>(
                savedDepartment,
                HttpStatus.CREATED
        );

    }





    /*
     * Get all departments.
     *
     * GET /api/departments
     */
    @GetMapping
    public ResponseEntity<List<DepartmentDto>> getAllDepartments(){


        List<DepartmentDto> departments =
                departmentService.getAllDepartments();



        return ResponseEntity.ok(departments);

    }





    /*
     * Get Department by ID.
     *
     * GET /api/departments/{deptId}
     *
     * Example:
     *
     * /api/departments/11
     */
    @GetMapping("/{deptId}")
    public ResponseEntity<DepartmentDto> getDepartmentById(
            @PathVariable Long deptId) {


        DepartmentDto department =
                departmentService.getDepartmentById(deptId);



        return ResponseEntity.ok(department);

    }





    /*
     * Update Department.
     *
     * PUT /api/departments/{deptId}
     */
    @PutMapping("/{deptId}")
    public ResponseEntity<DepartmentDto> updateDepartment(
    		
            @PathVariable Long deptId,
            @Valid @RequestBody DepartmentDto departmentDto) {



        DepartmentDto updatedDepartment =
                departmentService.updateDepartment(
                        deptId,
                        departmentDto
                );



        return ResponseEntity.ok(updatedDepartment);

    }





    /*
     * Delete Department.
     *
     * DELETE /api/departments/{deptId}
     */
    @DeleteMapping("/{deptId}")
    public ResponseEntity<String> deleteDepartment(
            @PathVariable Long deptId) {



        departmentService.deleteDepartment(deptId);



        return ResponseEntity.ok(
                "Department deleted successfully"
        );

    }

}