package com.ems.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasswordResetToken {


	@Id
	@GeneratedValue(
	        strategy = GenerationType.SEQUENCE,
	        generator = "PASSWORD_RESET_TOKEN_SEQ_GEN"
	)
	@SequenceGenerator(
	        name = "PASSWORD_RESET_TOKEN_SEQ_GEN",
	        sequenceName = "PASSWORD_RESET_TOKEN_SEQ",
	        allocationSize = 1
	)
	private Long tokenId;


    private String token;


    private String email;


    private LocalDateTime expiryDate;


}