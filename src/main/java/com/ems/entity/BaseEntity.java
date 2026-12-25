package com.ems.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

/*
 * 
 * @MappedSuperclass : tells Hibernate that this class is NOT a database table.
 *
 * It only provides common fields (id, createdAt, updatedAt, etc.)
 * to all child entity classes through inheritance.
 *
 * Hibernate copies these fields into the child entity tables.
 *
 * Example:
 * Employee extends BaseEntity
 * Department extends BaseEntity
 *
 * Result:
 * EMPLOYEE table will contain id, created_at, updated_at...
 * DEPARTMENT table will also contain id, created_at, updated_at...
 *
 * No separate BASE_ENTITY table will be created.
 */
@MappedSuperclass
public abstract class BaseEntity {

//    @Id
//    @SequenceGenerator(name="ems_seq_gen",sequenceName="EMS_SEQ",initialValue=101,allocationSize=1)
//    @GeneratedValue(generator="ems_seq_gen",strategy = GenerationType.SEQUENCE)
//    private Long id;

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @PrePersist
   public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    /*
     * JPA Lifecycle Callback Methods
     *
     * @PrePersist -> Executes automatically before a new record is inserted.
     *                Used to initialize fields like createdAt and updatedAt.
     *
     * @PreUpdate  -> Executes automatically before an existing record is updated.
     *                Used to update fields like updatedAt.
     *
     * These methods are called automatically by Hibernate; no manual invocation is required.
     */

}