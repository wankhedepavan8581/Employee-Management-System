package com.ems.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ems.dto.ForgotPasswordRequestDto;
import com.ems.dto.ResetPasswordRequestDto;
import com.ems.dto.LoginRequestDto;
import com.ems.dto.LoginResponseDto;
import com.ems.service.AuthenticationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/auth")
@Validated
@RequiredArgsConstructor
public class AuthenticationController {


    private final AuthenticationService authenticationService;



    /*
     * Login Employee
     *
     * POST:
     * /auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto requestDto) {


        return ResponseEntity.ok(
                authenticationService.login(requestDto)
        );
    }



    /*
     * Generate Forgot Password Token
     *
     * POST:
     * /auth/password/forgot
     */
    @PostMapping("/password/forgot")
    public ResponseEntity<String> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDto dto) {


        String token =
                authenticationService
                .generatePasswordResetToken(
                        dto.getEmail()
                );


        return new ResponseEntity<>(
                token,
                HttpStatus.OK
        );
    }



    /*
     * Reset Password
     *
     * POST:
     * /auth/password/reset
     */
    @PostMapping("/password/reset")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequestDto dto) {


        authenticationService.resetPassword(
                dto
        );


        return ResponseEntity.ok(
                "Password reset successfully"
        );
    }

}