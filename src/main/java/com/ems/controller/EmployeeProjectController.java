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

import com.ems.dto.EmployeeProjectDto;
import com.ems.service.EmployeeProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employee-projects")
@RequiredArgsConstructor
public class EmployeeProjectController {

    private final EmployeeProjectService employeeProjectService;

    /*
     * Assign Employee to Project.
     *
     * POST:
     * /api/employee-projects
     */
    @PostMapping
    public ResponseEntity<EmployeeProjectDto> assignEmployeeToProject(
    		 @Valid @RequestBody EmployeeProjectDto employeeProjectDto) {

        EmployeeProjectDto savedAssignment =
                employeeProjectService.assignEmployeeToProject(employeeProjectDto);

        return new ResponseEntity<>(
                savedAssignment,
                HttpStatus.CREATED
        );
    }

    /*
     * Get all Employee-Project assignments.
     *
     * GET:
     * /api/employee-projects
     */
    @GetMapping
    public ResponseEntity<List<EmployeeProjectDto>> getAllAssignments() {

        return ResponseEntity.ok(
                employeeProjectService.getAllAssignments()
        );
    }

    /*
     * Get Assignment by ID.
     *
     * GET:
     * /api/employee-projects/{employeeProjectId}
     */
    @GetMapping("/{employeeProjectId}")
    public ResponseEntity<EmployeeProjectDto> getAssignmentById(
    		 @Valid   @PathVariable Long employeeProjectId) {

        return ResponseEntity.ok(
                employeeProjectService.getAssignmentById(employeeProjectId)
        );
    }

    /*
     * Update Assignment.
     *
     * PUT:
     * /api/employee-projects/{employeeProjectId}
     */
    @PutMapping("/{employeeProjectId}")
    public ResponseEntity<EmployeeProjectDto> updateAssignment(
    		 @Valid
    		@PathVariable Long employeeProjectId,
            @RequestBody EmployeeProjectDto employeeProjectDto) {

        return ResponseEntity.ok(
                employeeProjectService.updateAssignment(
                        employeeProjectId,
                        employeeProjectDto
                )
        );
    }

    /*
     * Delete Assignment.
     *
     * DELETE:
     * /api/employee-projects/{employeeProjectId}
     */
    @DeleteMapping("/{employeeProjectId}")
    public ResponseEntity<String> deleteAssignment(
            @PathVariable Long employeeProjectId) {

        employeeProjectService.deleteAssignment(employeeProjectId);

        return ResponseEntity.ok(
                "Employee project assignment deleted successfully."
        );
    }

}