package com.ems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    /*
     * Finds an Address by Pincode.
     *
     * Returns:
     * List of Addresses having the given pincode.
     */
    List<Address> findByPincode(String pincode);

    /*
     * Finds an Address by City.
     *
     * Returns:
     * List of Addresses belonging to the given city.
     */
    List<Address> findByCity(String city);

    /*
     * Finds an Address by State.
     *
     * Returns:
     * List of Addresses belonging to the given state.
     */
    List<Address> findByState(String state);

}