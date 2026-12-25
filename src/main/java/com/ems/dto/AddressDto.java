package com.ems.dto;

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
public class AddressDto {


    /*
     * Address ID.
     *
     * Used when sending existing address details
     * from server to client.
     */
    private Long addressId;


    /*
     * House number or street information.
     *
     * Example:
     * Flat No 101, MG Road
     */
    @NotBlank(message = "Street is required")
    @Size(max = 50,
            message = "Street cannot exceed 50 characters")
    private String street;


    /*
     * City name.
     *
     * Example:
     * Hyderabad
     */
    @NotBlank(message = "City is required")
    @Size(max = 50,
            message = "City cannot exceed 50 characters")
    private String city;


    /*
     * State name.
     *
     * Example:
     * Telangana
     */
    @NotBlank(message = "State is required")
    @Size(max = 50,
            message = "State cannot exceed 50 characters")
    private String state;


    /*
     * Country name.
     *
     * Example:
     * India
     */
    @NotBlank(message = "Country is required")
    @Size(max = 50,
            message = "Country cannot exceed 50 characters")
    private String country;


    /*
     * Postal code of address.
     *
     * Example:
     * 500001
     */
    @NotBlank(message = "Pincode is required")
    @Pattern(
            regexp = "^[0-9]{6}$",
            message = "Pincode must contain exactly 6 digits"
    )
    private String pincode;

}