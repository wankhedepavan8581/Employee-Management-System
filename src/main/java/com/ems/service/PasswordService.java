package com.ems.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ems.dto.ResetPasswordRequestDto;
import com.ems.entity.Employee;
import com.ems.entity.PasswordResetToken;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.PasswordResetTokenRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PasswordService {


    private final EmployeeRepository employeeRepository;

    private final PasswordResetTokenRepository tokenRepository;

    private final PasswordEncoder passwordEncoder;



    public String forgotPassword(
            String email){


        Employee employee =
                employeeRepository
                .findByEmail(email)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                    "Employee not found")
                );


        String token =
                UUID.randomUUID().toString();



        PasswordResetToken resetToken =
                PasswordResetToken.builder()
                .email(email)
                .token(token)
                .expiryDate(
                    LocalDateTime.now()
                    .plusMinutes(15)
                )
                .build();



        tokenRepository.save(resetToken);



        return token;

    }



    public String resetPassword(
            ResetPasswordRequestDto dto){


        PasswordResetToken resetToken =
                tokenRepository
                .findByToken(dto.getToken())
                .orElseThrow(
                () -> new ResourceNotFoundException(
                "Invalid token")
                );



        if(resetToken.getExpiryDate()
                .isBefore(LocalDateTime.now())){


            throw new RuntimeException(
                    "Token expired"
            );
        }



        Employee employee =
                employeeRepository
                .findByEmail(resetToken.getEmail())
                .get();



        employee.setPassword(
                passwordEncoder.encode(
                        dto.getNewPassword()
                )
        );



        employeeRepository.save(employee);


        tokenRepository.delete(resetToken);



        return "Password updated successfully";

    }

}