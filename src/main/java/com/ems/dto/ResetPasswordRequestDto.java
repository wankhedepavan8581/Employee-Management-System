package com.ems.dto;


import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetPasswordRequestDto {


    private String token;


    @Size(min = 6, message = "Password must contain minimum 6 characters")
    private String newPassword;

}