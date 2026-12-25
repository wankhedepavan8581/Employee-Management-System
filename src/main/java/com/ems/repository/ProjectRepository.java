package com.ems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Project;
import com.ems.enums.ProjectStatus;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /*
     * Finds a Project by Project Code.
     *
     * Returns:
     * Optional<Project> if found,
     * otherwise Optional.empty().
     */
    Optional<Project> findByProjectCode(String projectCode);

    /*
     * Finds a Project by Project Name.
     *
     * Returns:
     * Optional<Project> if found,
     * otherwise Optional.empty().
     */
    Optional<Project> findByProjectName(String projectName);

    /*
     * Checks whether the given Project Code already exists.
     *
     * Returns:
     * true  -> if project exists.
     * false -> if project does not exist.
     */
    boolean existsByProjectCode(String projectCode);

    /*
     * Checks whether the given Project Name already exists.
     *
     * Returns:
     * true  -> if project exists.
     * false -> if project does not exist.
     */
    boolean existsByProjectName(String projectName);

    /*
     * Returns all Projects having the given status.
     */
    List<Project> findByStatus(ProjectStatus status);
    /*
     * Dashboard:
     *
     * Counts projects based on status.
     *
     * Example:
     * IN_PROGRESS projects count.
     */
    long countByStatus(ProjectStatus status);

}