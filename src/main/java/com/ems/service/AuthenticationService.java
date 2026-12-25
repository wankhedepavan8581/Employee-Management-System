package com.ems.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.ems.dto.LoginRequestDto;
import com.ems.dto.LoginResponseDto;
import com.ems.dto.ResetPasswordRequestDto;
import com.ems.entity.Employee;
import com.ems.entity.PasswordResetToken;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.PasswordResetTokenRepository;
import com.ems.security.JwtService;

@Service
public class AuthenticationService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordResetTokenRepository passwordResetTokenRepository;

    /*
     * Login Employee.
     */
    public LoginResponseDto login(LoginRequestDto requestDto) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDto.getEmail(),
                        requestDto.getPassword()));

        Employee employee =
                employeeRepository
                        .findByEmail(requestDto.getEmail())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Invalid Email"
                                )
                        );

        String token =
                jwtService.generateToken(
                        employee.getEmail()
                );

        LoginResponseDto response =
                new LoginResponseDto();

        response.setToken(token);
        response.setEmail(employee.getEmail());
        response.setRole(employee.getRole().getRoleName());
        response.setMessage("Login Successful");

        return response;
    }

    /*
     * Generate Password Reset Token.
     */
    public String generatePasswordResetToken(String email) {

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Employee not found"
                                )
                        );

        String token =
                UUID.randomUUID().toString();

        PasswordResetToken resetToken =
                PasswordResetToken.builder()
                        .email(employee.getEmail())
                        .token(token)
                        .expiryDate(
                                LocalDateTime.now().plusMinutes(15)
                        )
                        .build();

        passwordResetTokenRepository.save(resetToken);

        return token;
    }

    /*
     * Reset Password.
     */
    public void resetPassword(
            ResetPasswordRequestDto dto) {

        PasswordResetToken resetToken =
                passwordResetTokenRepository
                        .findByToken(dto.getToken())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Invalid token"
                                )
                        );

        if (resetToken.getExpiryDate()
                .isBefore(LocalDateTime.now())) {

            throw new RuntimeException(
                    "Token expired"
            );
        }

        Employee employee =
                employeeRepository
                        .findByEmail(resetToken.getEmail())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Employee not found"
                                )
                        );

        employee.setPassword(
                passwordEncoder.encode(
                        dto.getNewPassword()
                )
        );

        employeeRepository.save(employee);

        // Delete token after successful reset
        passwordResetTokenRepository.delete(resetToken);
    }

}