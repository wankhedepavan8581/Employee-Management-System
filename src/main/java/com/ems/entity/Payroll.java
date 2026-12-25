package com.ems.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ems.enums.PayrollStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "EMS_PAYROLL")
public class Payroll extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "payroll_seq_gen",
            sequenceName = "EMS_PAYROLL_SEQ",
            initialValue = 7001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "payroll_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "PAYROLL_ID")
    private Long payrollId;

    /*
     * Payroll month.
     *
     * Example:
     * JULY
     */
    @Column(name = "PAYROLL_MONTH", nullable = false, length = 20)
    private String payrollMonth;

    /*
     * Payroll year.
     *
     * Example:
     * 2026
     */
    @Column(name = "PAYROLL_YEAR", nullable = false)
    private Integer payrollYear;

    /*
     * Employee basic salary.
     */
    @Column(name = "BASIC_SALARY", nullable = false, precision = 10, scale = 2)
    private BigDecimal basicSalary;

    /*
     * Employee bonus amount.
     */
    @Column(name = "BONUS", precision = 10, scale = 2)
    private BigDecimal bonus;

    /*
     * Employee deductions.
     */
    @Column(name = "DEDUCTIONS", precision = 10, scale = 2)
    private BigDecimal deductions;

    /*
     * Gross salary.
     *
     * Formula:
     * basicSalary + bonus
     */
    @Column(name = "GROSS_SALARY", precision = 10, scale = 2)
    private BigDecimal grossSalary;

    /*
     * Net salary.
     *
     * Formula:
     * grossSalary - deductions
     */
    @Column(name = "NET_SALARY", precision = 10, scale = 2)
    private BigDecimal netSalary;

    /*
     * Payroll generation date.
     */
    @Column(name = "GENERATED_DATE", nullable = false)
    private LocalDate generatedDate;

    /*
     * Payroll payment status.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENT_STATUS", nullable = false)
    private PayrollStatus paymentStatus;

    /*
     * Many Payroll records belong to One Employee.
     * Foreign Key : EMPLOYEE_ID
     */
    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;

}