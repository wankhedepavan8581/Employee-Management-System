package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.DepartmentDto;
import com.ems.entity.Department;


@Component
public class DepartmentMapper {


    /*
     * Converts Department Entity to DepartmentDto.
     *
     * Used while sending department data
     * from server to client.
     */
    public DepartmentDto toDto(Department department) {

        if (department == null) {
            return null;
        }

        return DepartmentDto.builder()// creates temporary builder Object eg.DepartmentDtoBuilder
                .deptId(department.getDeptId())
                .departmentName(department.getDepartmentName())
                .description(department.getDescription())
                .build();// creates actual object by taking all values eg. DepartmentDto present inside dto package
    }



    /*
     * Converts DepartmentDto to Department Entity.
     *
     * Used while saving department data
     * into database.
     */
    public Department toEntity(DepartmentDto departmentDto) {

        if (departmentDto == null) {
            return null;
        }

        Department department = new Department();

        department.setDeptId(departmentDto.getDeptId());
        department.setDepartmentName(departmentDto.getDepartmentName());
        department.setDescription(departmentDto.getDescription());

        return department;
    }

}