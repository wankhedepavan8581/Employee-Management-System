package com.ems.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ROLES")
public class Role extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "role_seq_generator")
    @SequenceGenerator(
            name = "role_seq_generator",
            sequenceName = "ROLE_SEQ",
            initialValue=1,
            allocationSize = 1
    )
    @Column(name = "ROLE_ID")
    private Long roleId;

    @Column(name = "ROLE_NAME", nullable = false, unique = true, length = 50)
    private String roleName;

    @Column(name = "DESCRIPTION", length = 250)
    private String description;

    /*
     * One Role can be assigned to multiple Employees.
     *
     * mappedBy = "role" means Employee owns the relationship
     * because Employee contains the foreign key (ROLE_ID).
     *
     * No extra join table will be created.
     */
    @OneToMany(mappedBy = "role")
    private List<Employee> employees = new ArrayList<>();

}