package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.ProjectDto;
import com.ems.entity.Project;

@Component
public class ProjectMapper {

    /*
     * Converts Project Entity to ProjectDto.
     *
     * Used when sending project information
     * from backend to frontend.
     */
    public ProjectDto toDto(Project project) {

        if (project == null) {
            return null;
        }

        return ProjectDto.builder()

                .projectId(
                        project.getProjectId()
                )

                .projectCode(
                        project.getProjectCode()
                )

                .projectName(
                        project.getProjectName()
                )

                .description(
                        project.getDescription()
                )

                .clientName(
                        project.getClientName()
                )

                .budget(
                        project.getBudget()
                )

                .startDate(
                        project.getStartDate()
                )

                .endDate(
                        project.getEndDate()
                )

                .status(
                        project.getStatus()
                )

                .build();
    }

    /*
     * Converts ProjectDto to Project Entity.
     *
     * Used while creating/updating project.
     *
     * Employee assignments are not mapped here
     * because EmployeeProject manages that relationship.
     */
    public Project toEntity(ProjectDto dto) {

        if (dto == null) {
            return null;
        }

        Project project = new Project();

        project.setProjectCode(
                dto.getProjectCode()
        );

        project.setProjectName(
                dto.getProjectName()
        );

        project.setDescription(
                dto.getDescription()
        );

        project.setClientName(
                dto.getClientName()
        );

        project.setBudget(
                dto.getBudget()
        );

        project.setStartDate(
                dto.getStartDate()
        );

        project.setEndDate(
                dto.getEndDate()
        );

        project.setStatus(
                dto.getStatus()
        );

        return project;
    }

}