package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.EmployeeRequestDto;
import com.ems.dto.EmployeeResponseDto;
import com.ems.entity.Employee;
import com.ems.entity.Salary;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class EmployeeMapper {


    private final DepartmentMapper departmentMapper;

    private final RoleMapper roleMapper;

    private final AddressMapper addressMapper;



    /*
     * Converts Employee Entity to EmployeeResponseDto.
     */
public EmployeeResponseDto toDto(Employee employee) {


    if(employee == null) {
        return null;
    }


    Salary latestSalary = null;


    if(employee.getSalaries() != null &&
       !employee.getSalaries().isEmpty()) {


        latestSalary =
                employee.getSalaries()
                        .get(employee.getSalaries().size() - 1);

    }



    return EmployeeResponseDto.builder()

            .employeeId(
                    employee.getEmployeeId()
            )


            .firstName(
                    employee.getFirstName()
            )


            .lastName(
                    employee.getLastName()
            )


            .email(
                    employee.getEmail()
            )


            .mobileNumber(
                    employee.getMobileNumber()
            )


            /*
             * Salary mapping
             */
            .salaryId(
                    latestSalary != null
                    ? latestSalary.getSalaryId()
                    : null
            )


            .salary(
                    latestSalary != null
                    ? latestSalary.getBasicSalary()
                    : null
            )


            .bonus(
                    latestSalary != null
                    ? latestSalary.getBonus()
                    : null
            )


            .deduction(
                    latestSalary != null
                    ? latestSalary.getDeductions()
                    : null
            )


            .netSalary(
                    latestSalary != null
                    ? latestSalary.getNetSalary()
                    : null
            )


            .joiningDate(
                    employee.getJoiningDate()
            )


            .department(
                    departmentMapper.toDto(
                            employee.getDepartment()
                    )
            )


            .role(
                    roleMapper.toDto(
                            employee.getRole()
                    )
            )


            .address(
                    addressMapper.toDto(
                            employee.getAddress()
                    )
            )


            .build();

}


    /*
     * Converts EmployeeRequestDto to Employee Entity.
     */
 public Employee toEntity(EmployeeRequestDto dto) {


    if(dto == null) {
        return null;
    }


    Employee employee = new Employee();


    employee.setEmployeeCode(
            dto.getEmployeeCode()
    );


    employee.setFirstName(
            dto.getFirstName()
    );


    employee.setLastName(
            dto.getLastName()
    );


    employee.setEmail(
            dto.getEmail()
    );


    employee.setPassword(
            dto.getPassword()
    );


    employee.setMobileNumber(
            dto.getMobileNumber()
    );


    employee.setGender(
            dto.getGender()
    );


    employee.setDateOfBirth(
            dto.getDateOfBirth()
    );


    employee.setJoiningDate(
            dto.getJoiningDate()
    );


    employee.setStatus(
            dto.getStatus()
    );
    if(dto.getAddress() != null) {

        employee.setAddress(
                addressMapper.toEntity(dto.getAddress())
        );

    }

    return employee;

}

}