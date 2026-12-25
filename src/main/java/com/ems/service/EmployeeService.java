package com.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ems.dto.DepartmentDto;
import com.ems.dto.EmployeeRequestDto;
import com.ems.dto.EmployeeResponseDto;
import com.ems.dto.PageResponseDto;
import com.ems.dto.ProfileRequestDto;
import com.ems.dto.ProfileResponseDto;
import com.ems.dto.RoleDto;
import com.ems.entity.Department;
import com.ems.entity.Employee;
import com.ems.entity.Role;
import com.ems.exception.DuplicateResourceException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.AddressMapper;
import com.ems.mapper.EmployeeMapper;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {


    private final EmployeeRepository employeeRepository;

    private final DepartmentRepository departmentRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final EmployeeMapper employeeMapper;

    private final AddressMapper addressMapper;


    /*
     * Create new Employee.
     */
    public EmployeeResponseDto createEmployee(
            EmployeeRequestDto dto) {


        if (employeeRepository.existsByEmployeeCode(dto.getEmployeeCode())) {

            throw new DuplicateResourceException(
                    "Employee code already exists"
            );
        }


        if (employeeRepository.existsByEmail(dto.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }


        if (employeeRepository.existsByMobileNumber(dto.getMobileNumber())) {

            throw new DuplicateResourceException(
                    "Mobile number already exists"
            );
        }


        Department department =
                departmentRepository
                        .findById(dto.getDepartmentId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Department not found"
                                )
                        );


        Role role =
                roleRepository
                        .findById(dto.getRoleId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Role not found"
                                )
                        );


        Employee employee =
                employeeMapper.toEntity(dto);


        employee.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );


        employee.setDepartment(department);

        employee.setRole(role);


        Employee savedEmployee =
                employeeRepository.save(employee);


        return employeeMapper.toDto(savedEmployee);
    }



    /*
     * Get all employees.
     */
    public List<EmployeeResponseDto> getAllEmployees() {

        return employeeRepository
        		.findAllEmployeesWithSalary()
                .stream()
                .map(employeeMapper::toDto)
                .toList();
    }



    /*
     * Get Employee by ID.
     */
    public EmployeeResponseDto getEmployeeById(
            Long employeeId) {


        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found with id : "
                                                + employeeId
                                )
                        );


        return employeeMapper.toDto(employee);
    }



    /*
     * Update Employee.
     */
    public EmployeeResponseDto updateEmployee(
            Long employeeId,
            EmployeeRequestDto dto) {


        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );


        employee.setFirstName(dto.getFirstName());

        employee.setLastName(dto.getLastName());

        employee.setEmail(dto.getEmail());

        employee.setMobileNumber(dto.getMobileNumber());

        employee.setJoiningDate(dto.getJoiningDate());



        Department department =
                departmentRepository
                        .findById(dto.getDepartmentId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Department not found"
                                )
                        );


        Role role =
                roleRepository
                        .findById(dto.getRoleId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Role not found"
                                )
                        );


        employee.setDepartment(department);

        employee.setRole(role);



        /*
         * Update Address.
         *
         * Used for old employees
         * where ADDRESS_ID is NULL.
         */
        if(dto.getAddress() != null) {

            employee.setAddress(
                    addressMapper.toEntity(dto.getAddress())
            );
        }



        Employee updatedEmployee =
                employeeRepository.save(employee);


        return employeeMapper.toDto(updatedEmployee);
    }



    /*
     * Delete Employee.
     */
    public void deleteEmployee(Long employeeId) {


        Employee employee =
                employeeRepository
                        .findById(employeeId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );


        employeeRepository.delete(employee);
    }



    /*
     * Get employees by department.
     */
    public List<EmployeeResponseDto> getEmployeesByDepartment(
            Long deptId) {


        Department department =
                departmentRepository
                        .findById(deptId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Department not found"
                                )
                        );


        return employeeRepository
                .findByDepartment(department)
                .stream()
                .map(employeeMapper::toDto)
                .toList();
    }



    /*
     * Get employees by role.
     */
    public List<EmployeeResponseDto> getEmployeesByRole(
            Long roleId) {


        Role role =
                roleRepository
                        .findById(roleId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Role not found"
                                )
                        );


        return employeeRepository
                .findByRole(role)
                .stream()
                .map(employeeMapper::toDto)
                .toList();
    }
    /*
     * Get Employees with Pagination and Sorting.
     *
     * Example:
     *
     * page = 0
     * size = 10
     * sortBy = firstName
     * direction = asc
     */
    public PageResponseDto<EmployeeResponseDto> getEmployeesWithPagination(
            int page,
            int size,
            String sortBy,
            String direction) {


        Sort sort =
                direction.equalsIgnoreCase("desc")
                ?
                Sort.by(sortBy).descending()
                :
                Sort.by(sortBy).ascending();



        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sort
                );



        Page<Employee> employeePage =
                employeeRepository.findAll(pageable);



        List<EmployeeResponseDto> employees =
                employeePage
                .getContent()
                .stream()
                .map(employeeMapper::toDto)
                .toList();



        return PageResponseDto
                .<EmployeeResponseDto>builder()

                .content(employees)

                .pageNumber(
                        employeePage.getNumber()
                )

                .pageSize(
                        employeePage.getSize()
                )

                .totalElements(
                        employeePage.getTotalElements()
                )

                .totalPages(
                        employeePage.getTotalPages()
                )

                .build();

    }
    /*
     * Get Logged-in Employee Profile.
     */
    public ProfileResponseDto getMyProfile() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        return ProfileResponseDto.builder()

                .employeeId(employee.getEmployeeId())
                .employeeCode(employee.getEmployeeCode())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .mobileNumber(employee.getMobileNumber())
                .dateOfBirth(employee.getDateOfBirth())
                .joiningDate(employee.getJoiningDate())
                .status(employee.getStatus())
                .department(employee.getDepartment() != null
                        ? DepartmentDto.builder()
                                .deptId(employee.getDepartment().getDeptId())
                                .departmentName(employee.getDepartment().getDepartmentName())
                                .description(employee.getDepartment().getDescription())
                                .build()
                        : null)
                .role(employee.getRole() != null
                        ? RoleDto.builder()
                                .roleId(employee.getRole().getRoleId())
                                .roleName(employee.getRole().getRoleName())
                                .description(employee.getRole().getDescription())
                                .build()
                        : null)
                .address(employee.getAddress() != null
                        ? addressMapper.toDto(employee.getAddress())
                        : null)

                .build();
    }
    
    /*
     * Update Logged-in Employee Profile.
     */
    public ProfileResponseDto updateMyProfile(
            ProfileRequestDto dto) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        employee.setFirstName(dto.getFirstName());

        employee.setLastName(dto.getLastName());

        employee.setMobileNumber(dto.getMobileNumber());

        if (dto.getAddress() != null) {

            employee.setAddress(
                    addressMapper.toEntity(dto.getAddress())
            );
        }

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return ProfileResponseDto.builder()

                .employeeId(updatedEmployee.getEmployeeId())
                .employeeCode(updatedEmployee.getEmployeeCode())
                .firstName(updatedEmployee.getFirstName())
                .lastName(updatedEmployee.getLastName())
                .email(updatedEmployee.getEmail())
                .mobileNumber(updatedEmployee.getMobileNumber())
                .dateOfBirth(updatedEmployee.getDateOfBirth())
                .joiningDate(updatedEmployee.getJoiningDate())
                .status(updatedEmployee.getStatus())
                .department(updatedEmployee.getDepartment() != null
                        ? DepartmentDto.builder()
                                .deptId(updatedEmployee.getDepartment().getDeptId())
                                .departmentName(updatedEmployee.getDepartment().getDepartmentName())
                                .description(updatedEmployee.getDepartment().getDescription())
                                .build()
                        : null)
                .role(updatedEmployee.getRole() != null
                        ? RoleDto.builder()
                                .roleId(updatedEmployee.getRole().getRoleId())
                                .roleName(updatedEmployee.getRole().getRoleName())
                                .description(updatedEmployee.getRole().getDescription())
                                .build()
                        : null)
                .address(updatedEmployee.getAddress() != null
                        ? addressMapper.toDto(updatedEmployee.getAddress())
                        : null)

                .build();
    }
    

}