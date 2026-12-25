package com.ems.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.RoleDto;
import com.ems.service.RoleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {



    private final RoleService roleService;




    /*
     * Create new Role.
     *
     * POST:
     * /api/roles
     *
     * Example Body:
     *
     * {
     *   "roleName":"MANAGER",
     *   "description":"Handles team operations"
     * }
     */
    @PostMapping
    public ResponseEntity<RoleDto> createRole(
            @Valid @RequestBody RoleDto roleDto) {



        RoleDto savedRole =
                roleService.createRole(roleDto);



        return new ResponseEntity<>(
                savedRole,
                HttpStatus.CREATED
        );

    }





    /*
     * Get all Roles.
     *
     * GET:
     * /api/roles
     */
    @GetMapping
    public ResponseEntity<List<RoleDto>> getAllRoles(){



        List<RoleDto> roles =
                roleService.getAllRoles();



        return ResponseEntity.ok(roles);

    }





    /*
     * Get Role by ID.
     *
     * GET:
     * /api/roles/{roleId}
     */
    @GetMapping("/{roleId}")
    public ResponseEntity<RoleDto> getRoleById(
            @PathVariable Long roleId) {



        RoleDto role =
                roleService.getRoleById(roleId);



        return ResponseEntity.ok(role);

    }





    /*
     * Update Role.
     *
     * PUT:
     * /api/roles/{roleId}
     */
    @PutMapping("/{roleId}")
    public ResponseEntity<RoleDto> updateRole(
            @PathVariable Long roleId,
            @Valid @RequestBody RoleDto roleDto) {



        RoleDto updatedRole =
                roleService.updateRole(
                        roleId,
                        roleDto
                );



        return ResponseEntity.ok(updatedRole);

    }





    /*
     * Delete Role.
     *
     * DELETE:
     * /api/roles/{roleId}
     */
    @DeleteMapping("/{roleId}")
    public ResponseEntity<String> deleteRole(
            @PathVariable Long roleId) {



        roleService.deleteRole(roleId);



        return ResponseEntity.ok(
                "Role deleted successfully"
        );

    }

}