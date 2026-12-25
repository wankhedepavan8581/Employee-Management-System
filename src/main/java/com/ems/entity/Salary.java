package com.ems.entity;

import java.math.BigDecimal;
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
@Table(name = "EMS_SALARY")
public class Salary extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_SALARY_SEQ",
            initialValue = 10001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "SALARY_ID")
    private Long salaryId;

    @Column(name = "BASIC_SALARY", nullable = false, precision = 10, scale = 2)
    private BigDecimal basicSalary;

    @Column(name = "BONUS", precision = 10, scale = 2)
    private BigDecimal bonus;

    @Column(name = "DEDUCTIONS", precision = 10, scale = 2)
    private BigDecimal deductions;

    @Column(name = "NET_SALARY", precision = 10, scale = 2)
    private BigDecimal netSalary;

    @Column(name = "EFFECTIVE_DATE", nullable = false)
    private LocalDate effectiveDate;

    /*
     * Many Salary records belong to One Employee.
     * Foreign Key : EMPLOYEE_ID
     */
    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;

}