package com.ems.controller;
import com.ems.dto.PageResponseDto;
import org.springframework.web.bind.annotation.RequestParam;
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

import com.ems.dto.ProjectDto;
import com.ems.service.ProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    /*
     * Create new Project.
     *
     * POST:
     * /api/projects
     */
    @PostMapping
    public ResponseEntity<ProjectDto> createProject(
    		 @Valid    @RequestBody ProjectDto projectDto) {

        ProjectDto savedProject =
                projectService.createProject(projectDto);

        return new ResponseEntity<>(
                savedProject,
                HttpStatus.CREATED
        );
    }

    /*
     * Get all Projects.
     *
     * GET:
     * /api/projects
     */
    @GetMapping
    public ResponseEntity<List<ProjectDto>> getAllProjects() {

        return ResponseEntity.ok(
                projectService.getAllProjects()
        );
    }

    /*
     * Get Project by ID.
     *
     * GET:
     * /api/projects/{projectId}
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectDto> getProjectById(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                projectService.getProjectById(projectId)
        );
    }

    /*
     * Update Project.
     *
     * PUT:
     * /api/projects/{projectId}
     */
    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectDto> updateProject(
    		 @Valid
            @PathVariable Long projectId,
            @RequestBody ProjectDto projectDto) {

        return ResponseEntity.ok(
                projectService.updateProject(
                        projectId,
                        projectDto
                )
        );
    }

    /*
     * Delete Project.
     *
     * DELETE:
     * /api/projects/{projectId}
     */
    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(
            @PathVariable Long projectId) {

        projectService.deleteProject(projectId);

        return ResponseEntity.ok(
                "Project deleted successfully."
        );
        
        
    }
    /*
     * Get Projects with Pagination and Sorting.
     *
     * GET:
     * /api/projects/page
     *
     * Example:
     * /api/projects/page?page=0&size=5&sortBy=projectName&direction=asc
     */
    @GetMapping("/page")
    public ResponseEntity<PageResponseDto<ProjectDto>> getProjectsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "projectName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {


        return ResponseEntity.ok(
                projectService.getProjectsWithPagination(
                        page,
                        size,
                        sortBy,
                        direction
                )
        );

    }

}