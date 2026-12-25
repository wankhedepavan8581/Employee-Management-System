package com.ems.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_ADDRESS")
public class Address extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_ADDRESS_SEQ",
            initialValue = 1001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "ADDRESS_ID")
    private Long addressId;

    @Column(name = "ADDRESS_LINE_1", nullable = false, length = 150)
    private String addressLine1;

    @Column(name = "ADDRESS_LINE_2", length = 150)
    private String addressLine2;
    
    @Column(name = "STREET", nullable = false, length = 50)
    private String street;

    @Column(name = "CITY", nullable = false, length = 50)
    private String city;

    @Column(name = "STATE", nullable = false, length = 50)
    private String state;

    @Column(name = "COUNTRY", nullable = false, length = 50)
    private String country;

    @Column(name = "PINCODE", nullable = false, length = 6)
    private String pincode;

    @Column(name = "LANDMARK", length = 100)
    private String landmark;

    /*
     * One Address belongs to One Employee.
     *
     * mappedBy = "address" means Employee owns the relationship
     * because Employee contains the foreign key (ADDRESS_ID).
     */
    @OneToOne(mappedBy = "address")
    private Employee employee;

}