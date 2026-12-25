package com.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.DepartmentDto;
import com.ems.entity.Department;
import com.ems.exception.DuplicateResourceException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.DepartmentMapper;
import com.ems.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    private final DepartmentMapper departmentMapper;

    /*
     * Create new department.
     */
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {

        boolean exists =
                departmentRepository
                .existsByDepartmentName(
                        departmentDto.getDepartmentName()
                );

        if (exists) {

            throw new DuplicateResourceException(
                    "Department already exists with name : "
                            + departmentDto.getDepartmentName()
            );
        }

        Department department =
                departmentMapper.toEntity(departmentDto);

        Department savedDepartment =
                departmentRepository.save(department);

        return departmentMapper.toDto(savedDepartment);

    }

    /*
     * Get all departments.
     */
    public List<DepartmentDto> getAllDepartments() {

        return departmentRepository
                .findAll()
                .stream()
                .map(departmentMapper::toDto)
                .toList();

    }

    /*
     * Get department by ID.
     */
    public DepartmentDto getDepartmentById(Long deptId) {

        Department department =
                departmentRepository
                .findById(deptId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Department not found with id : "
                                        + deptId
                        )
                );

        return departmentMapper.toDto(department);

    }

    /*
     * Update existing department.
     */
    public DepartmentDto updateDepartment(
            Long deptId,
            DepartmentDto departmentDto) {

        Department existingDepartment =
                departmentRepository
                .findById(deptId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Department not found with id : "
                                        + deptId
                        )
                );

        existingDepartment.setDepartmentName(
                departmentDto.getDepartmentName()
        );

        existingDepartment.setDescription(
                departmentDto.getDescription()
        );

        Department updatedDepartment =
                departmentRepository.save(existingDepartment);

        return departmentMapper.toDto(updatedDepartment);

    }

    /*
     * Delete department by ID.
     */
    public void deleteDepartment(Long deptId) {

        Department department =
                departmentRepository
                .findById(deptId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Department not found with id : "
                                        + deptId
                        )
                );

        departmentRepository.delete(department);

    }

}