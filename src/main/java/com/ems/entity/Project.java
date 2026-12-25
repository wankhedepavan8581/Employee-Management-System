package com.ems.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ems.enums.ProjectStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_PROJECT")
public class Project extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_PROJECT_SEQ",
            initialValue = 2001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "PROJECT_ID")
    private Long projectId;

    @Column(name = "PROJECT_CODE", nullable = false, unique = true, length = 20)
    private String projectCode;

    @Column(name = "PROJECT_NAME", nullable = false, unique = true, length = 100)
    private String projectName;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Column(name = "CLIENT_NAME", nullable = false, length = 100)
    private String clientName;

    @Column(name = "START_DATE", nullable = false)
    private LocalDate startDate;

    @Column(name = "END_DATE")
    private LocalDate endDate;

    @Column(name = "BUDGET", precision = 12, scale = 2)
    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private ProjectStatus status;

    /*
     * One Project can have multiple Employee Assignments.
     *
     * mappedBy = "project" because EmployeeProject
     * owns the relationship.
     */
    @OneToMany(mappedBy = "project")
    private List<EmployeeProject> employeeProjects = new ArrayList<>();






}