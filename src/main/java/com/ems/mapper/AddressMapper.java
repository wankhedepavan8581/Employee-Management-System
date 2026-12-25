package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.AddressDto;
import com.ems.entity.Address;


@Component
public class AddressMapper {


    /*
     * Converts Address Entity to AddressDto.
     *
     * Used when sending address information
     * from server to client.
     */
    public AddressDto toDto(Address address) {


        if (address == null) {
            return null;
        }


        return AddressDto.builder()
                .addressId(address.getAddressId())
                .street(address.getStreet())
                .city(address.getCity())
                .state(address.getState())
                .country(address.getCountry())
                .pincode(address.getPincode())
                .build();

    }



    /*
     * Converts AddressDto to Address Entity.
     *
     * Used while saving/updating address
     * information into database.
     */
    public Address toEntity(AddressDto addressDto) {


        if (addressDto == null) {
            return null;
        }


        Address address = new Address();

        address.setAddressLine1(addressDto.getStreet());

        address.setStreet(addressDto.getStreet());

        address.setCity(addressDto.getCity());

        address.setState(addressDto.getState());

        address.setCountry(addressDto.getCountry());

        address.setPincode(addressDto.getPincode());

        return address;

    }

}