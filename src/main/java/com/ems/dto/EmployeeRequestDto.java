package com.ems.dto;


import java.time.LocalDate;

import com.ems.enums.EmployeeStatus;
import com.ems.enums.Gender;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class EmployeeRequestDto {



    @NotBlank(message = "Employee code is required")
    private String employeeCode;



    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50,
    message = "First name must be between 2 and 50 characters")
    private String firstName;



    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50,
    message = "Last name must be between 2 and 50 characters")
    private String lastName;



    @NotBlank(message = "Email is required")
    @Email(message = "Enter valid email")
    private String email;



    @NotBlank(message = "Password is required")
    private String password;



    @NotBlank(message = "Mobile number is required")
    @Pattern(
        regexp = "^[0-9]{10}$",
        message = "Mobile number must contain 10 digits"
    )
    private String mobileNumber;



    @NotNull(message = "Gender is required")
    private Gender gender;



    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be a past date")
    private LocalDate dateOfBirth;



    @NotNull(message = "Joining date is required")
    private LocalDate joiningDate;



    @NotNull(message = "Employee status is required")
    private EmployeeStatus status;



    @NotNull(message = "Department is required")
    private Long departmentId;



    @NotNull(message = "Role is required")
    private Long roleId;



    @Valid
    private AddressDto address;

}