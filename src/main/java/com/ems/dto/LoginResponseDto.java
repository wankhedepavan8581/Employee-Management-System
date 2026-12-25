package com.ems.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDto {

    private String token;

    private String email;

    private String role;

    private String message;

}