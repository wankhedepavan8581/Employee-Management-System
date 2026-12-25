package com.ems.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDto {


    private Long employeeId;

    private String firstName;

    private String lastName;

    private String email;

    private String mobileNumber;


    /*
     * Salary details
     */
    private Long salaryId;

    private BigDecimal salary;

    private BigDecimal bonus;

    private BigDecimal deduction;

    private BigDecimal netSalary;


    private LocalDate joiningDate;


    private DepartmentDto department;

    private RoleDto role;

    private AddressDto address;

}