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
@Table(name = "DEPARTMENTS")
public class Department extends BaseEntity {
    @Id
    @SequenceGenerator(name="ems_seq_gen",sequenceName="EMS_DEPT_SEQ",initialValue=11,allocationSize=1)
    @GeneratedValue(generator="ems_seq_gen",strategy = GenerationType.SEQUENCE)
    private Long deptId;

    @Column(name = "DEPARTMENT_NAME", nullable = false, unique = true, length = 100)
    private String departmentName;

    @Column(name = "DESCRIPTION", length = 300)
    private String description;

    @Column(name = "LOCATION", length = 100)
    private String location;

    /*
     * One Department can have multiple Employees.
     *
     * mappedBy = "department" means the Employee entity owns
     * the relationship because it contains the foreign key.
     *
     * No extra join table will be created.
     */
    @OneToMany(mappedBy = "department")
    private List<Employee> employees = new ArrayList<>();

}