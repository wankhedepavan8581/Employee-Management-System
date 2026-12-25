package com.ems.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_EMPLOYEE_PROJECT")
public class EmployeeProject extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_EMP_PROJECT_SEQ",
            initialValue = 10001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "EMPLOYEE_PROJECT_ID")
    private Long employeeProjectId;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "PROJECT_ID", nullable = false)
    private Project project;

    @Column(name = "ASSIGNED_DATE", nullable = false)
    private LocalDate assignedDate;

    @Column(name = "RELEASED_DATE")
    private LocalDate releasedDate;

    @Column(name = "ROLE_IN_PROJECT", nullable = false, length = 50)
    private String roleInProject;

    @Column(name = "ALLOCATION_PERCENT", nullable = false)
    private Integer allocationPercent;

    @Column(name = "IS_ACTIVE", nullable = false)
    private Boolean isActive;

}