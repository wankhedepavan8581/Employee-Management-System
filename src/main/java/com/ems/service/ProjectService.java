package com.ems.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.ems.dto.PageResponseDto;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.ProjectDto;
import com.ems.entity.Project;
import com.ems.exception.DuplicateResourceException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.ProjectMapper;
import com.ems.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    private final ProjectMapper projectMapper;

    /*
     * Create new project.
     */
    public ProjectDto createProject(ProjectDto dto) {

        boolean exists =
                projectRepository.existsByProjectCode(
                        dto.getProjectCode()
                );

        if (exists) {

            throw new DuplicateResourceException(
                    "Project already exists with code : "
                            + dto.getProjectCode()
            );
        }

        Project project =
                projectMapper.toEntity(dto);

        Project savedProject =
                projectRepository.save(project);

        return projectMapper.toDto(savedProject);
    }

    /*
     * Get all projects.
     */
    public List<ProjectDto> getAllProjects() {

        return projectRepository
                .findAll()
                .stream()
                .map(projectMapper::toDto)
                .toList();
    }

    /*
     * Get project by ID.
     */
    public ProjectDto getProjectById(
            Long projectId) {

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Project not found with id : "
                                                + projectId
                                )
                        );

        return projectMapper.toDto(project);
    }

    /*
     * Update project.
     */
    public ProjectDto updateProject(
            Long projectId,
            ProjectDto dto) {

        Project existingProject =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Project not found"
                                )
                        );

        existingProject.setProjectCode(
                dto.getProjectCode()
        );

        existingProject.setProjectName(
                dto.getProjectName()
        );

        existingProject.setDescription(
                dto.getDescription()
        );

        existingProject.setClientName(
                dto.getClientName()
        );

        existingProject.setBudget(
                dto.getBudget()
        );
        
        existingProject.setStartDate(
                dto.getStartDate()
        );

        existingProject.setEndDate(
                dto.getEndDate()
        );

        existingProject.setStatus(
                dto.getStatus()
        );

        Project updatedProject =
                projectRepository.save(existingProject);

        return projectMapper.toDto(updatedProject);
    }

    /*
     * Delete project.
     */
    public void deleteProject(
            Long projectId) {

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Project not found"
                                )
                        );

        projectRepository.delete(project);
    }
    
    /*
     * Get Projects with Pagination and Sorting.
     *
     * Example:
     *
     * page = 0
     * size = 5
     * sortBy = projectName
     * direction = asc
     */
    public PageResponseDto<ProjectDto> getProjectsWithPagination(
            int page,
            int size,
            String sortBy,
            String direction) {


        Sort sort =
                direction.equalsIgnoreCase("desc")
                ?
                Sort.by(sortBy).descending()
                :
                Sort.by(sortBy).ascending();



        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sort
                );



        Page<Project> projectPage =
                projectRepository.findAll(pageable);



        List<ProjectDto> projects =
                projectPage
                .getContent()
                .stream()
                .map(projectMapper::toDto)
                .toList();



        return PageResponseDto
                .<ProjectDto>builder()

                .content(projects)

                .pageNumber(
                        projectPage.getNumber()
                )

                .pageSize(
                        projectPage.getSize()
                )

                .totalElements(
                        projectPage.getTotalElements()
                )

                .totalPages(
                        projectPage.getTotalPages()
                )

                .build();

    }

}