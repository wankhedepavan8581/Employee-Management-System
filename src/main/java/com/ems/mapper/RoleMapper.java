package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.RoleDto;
import com.ems.entity.Role;


@Component
public class RoleMapper {


    /*
     * Converts Role Entity to RoleDto.
     *
     * Used when sending role information
     * from server to client.
     */
    public RoleDto toDto(Role role) {

        if (role == null) {
            return null;
        }

        return RoleDto.builder()
                .roleId(role.getRoleId())
                .roleName(role.getRoleName())
                .description(role.getDescription())
                .build();
    }



    /*
     * Converts RoleDto to Role Entity.
     *
     * Used when saving role information
     * into database.
     */
    public Role toEntity(RoleDto roleDto) {

        if (roleDto == null) {
            return null;
        }


        Role role = new Role();

        role.setRoleId(roleDto.getRoleId());
        role.setRoleName(roleDto.getRoleName());
        role.setDescription(roleDto.getDescription());

        return role;
    }

}