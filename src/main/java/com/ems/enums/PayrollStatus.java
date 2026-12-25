package com.ems.enums;

/*
 * Represents the payment status of employee payroll.
 *
 * PENDING : Payroll generated but payment is not completed.
 *
 * PAID : Salary has been successfully paid to employee.
 *
 * FAILED : Payroll generation or payment failed.
 */
public enum PayrollStatus {

    PENDING,

    PAID,

    FAILED

}