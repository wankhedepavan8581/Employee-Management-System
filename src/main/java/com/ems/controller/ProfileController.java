package com.ems.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.ProfileRequestDto;
import com.ems.dto.ProfileResponseDto;
import com.ems.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final EmployeeService employeeService;

    /*
     * Get Logged-in Employee Profile.
     *
     * GET:
     * /api/profile
     */
    @GetMapping
    public ResponseEntity<ProfileResponseDto> getMyProfile() {

        return ResponseEntity.ok(
                employeeService.getMyProfile()
        );
    }

    /*
     * Update Logged-in Employee Profile.
     *
     * PUT:
     * /api/profile
     */
    @PutMapping
    public ResponseEntity<ProfileResponseDto> updateMyProfile(
            @Valid @RequestBody ProfileRequestDto dto) {

        return ResponseEntity.ok(
                employeeService.updateMyProfile(dto)
        );
    }

}