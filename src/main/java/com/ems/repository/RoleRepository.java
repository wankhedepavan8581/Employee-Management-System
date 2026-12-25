package com.ems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /*
     * Finds a Role by its name.
     *
     * Returns:
     * Optional<Role> containing the Role if found,
     * otherwise Optional.empty().
     */
    Optional<Role> findByRoleName(String roleName);

    /*
     * Checks whether a Role with the given role name exists.
     *
     * Returns:
     * true  -> if the role exists.
     * false -> if the role does not exist.
     *
     * Used to prevent duplicate role names before saving.
     */
    boolean existsByRoleName(String roleName);

}