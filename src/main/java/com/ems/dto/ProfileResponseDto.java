package com.ems.dto;

import java.time.LocalDate;

import com.ems.enums.EmployeeStatus;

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
public class ProfileResponseDto {

    /*
     * Employee ID.
     */
    private Long employeeId;

    /*
     * Employee Code.
     */
    private String employeeCode;

    /*
     * First Name.
     */
    private String firstName;

    /*
     * Last Name.
     */
    private String lastName;

    /*
     * Email.
     */
    private String email;

    /*
     * Mobile Number.
     */
    private String mobileNumber;

    /*
     * Date of Birth.
     */
    private LocalDate dateOfBirth;

    /*
     * Joining Date.
     */
    private LocalDate joiningDate;

    /*
     * Employee Status.
     */
    private EmployeeStatus status;

    /*
     * Department.
     */
    private DepartmentDto department;

    /*
     * Role.
     */
    private RoleDto role;

    /*
     * Address.
     */
    private AddressDto address;

}