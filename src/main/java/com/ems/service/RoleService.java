package com.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.RoleDto;
import com.ems.entity.Role;
import com.ems.exception.DuplicateResourceException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.RoleMapper;
import com.ems.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    private final RoleMapper roleMapper;

    /*
     * Create new role.
     *
     * DTO
     *  |
     * Mapper
     *  |
     * Entity
     *  |
     * Repository
     *  |
     * Database
     */
    public RoleDto createRole(RoleDto roleDto) {

        boolean exists =
                roleRepository
                .existsByRoleName(
                        roleDto.getRoleName()
                );

        if (exists) {

            throw new DuplicateResourceException(
                    "Role already exists with name : "
                            + roleDto.getRoleName()
            );
        }

        Role role =
                roleMapper.toEntity(roleDto);

        Role savedRole =
                roleRepository.save(role);

        return roleMapper.toDto(savedRole);

    }

    /*
     * Get all roles.
     */
    public List<RoleDto> getAllRoles() {

        return roleRepository
                .findAll()
                .stream()
                .map(roleMapper::toDto)
                .toList();

    }

    /*
     * Get role by ID.
     */
    public RoleDto getRoleById(Long roleId) {

        Role role =
                roleRepository
                .findById(roleId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Role not found with id : "
                                        + roleId
                        )
                );

        return roleMapper.toDto(role);

    }

    /*
     * Update existing role.
     */
    public RoleDto updateRole(
            Long roleId,
            RoleDto roleDto) {

        Role existingRole =
                roleRepository
                .findById(roleId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Role not found with id : "
                                        + roleId
                        )
                );

        existingRole.setRoleName(
                roleDto.getRoleName()
        );

        existingRole.setDescription(
                roleDto.getDescription()
        );

        Role updatedRole =
                roleRepository.save(existingRole);

        return roleMapper.toDto(updatedRole);

    }

    /*
     * Delete role.
     */
    public void deleteRole(Long roleId) {

        Role role =
                roleRepository
                .findById(roleId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Role not found with id : "
                                        + roleId
                        )
                );

        roleRepository.delete(role);

    }

}