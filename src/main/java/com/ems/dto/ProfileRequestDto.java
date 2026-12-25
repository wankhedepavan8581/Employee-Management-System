package com.ems.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequestDto {

    /*
     * Employee First Name.
     */
    @NotBlank(message = "First name is required")
    @Size(max = 50)
    private String firstName;

    /*
     * Employee Last Name.
     */
    @NotBlank(message = "Last name is required")
    @Size(max = 50)
    private String lastName;

    /*
     * Mobile Number.
     */
    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number"
    )
    private String mobileNumber;

    /*
     * Address.
     */
    @Valid
    private AddressDto address;

}