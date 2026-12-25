package com.ems.entity;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ems.enums.EmployeeStatus;
import com.ems.enums.Gender;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_EMPLOYEES")
public class Employee extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_EMP_SEQ",
            initialValue = 101,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "EMPLOYEE_ID")
    private Long employeeId;

    @Column(name = "EMPLOYEE_CODE", nullable = false, unique = true, length = 20)
    private String employeeCode;

    @Column(name = "FIRST_NAME", nullable = false, length = 50)
    private String firstName;

    @Column(name = "LAST_NAME", nullable = false, length = 50)
    private String lastName;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "PASSWORD", nullable = false)
    private String password;

    @Column(name = "MOBILE_NUMBER", nullable = false, unique = true, length = 10)
    private String mobileNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER", nullable = false)
    private Gender gender;

    @Column(name = "DATE_OF_BIRTH", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "JOINING_DATE", nullable = false)
    private LocalDate joiningDate;

    /*
     * One Employee can have multiple Salary records.
     *
     * mappedBy = "employee" because Salary
     * owns the relationship.
     */
    @OneToMany(
            mappedBy = "employee"        
    )
    private List<Salary> salaries = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private EmployeeStatus status;

    /*
     * Many Employees belong to One Department.
     * Foreign Key : DEPT_ID
     */
    @ManyToOne
    @JoinColumn(name = "DEPT_ID", nullable = false)
    private Department department;

    /*
     * Many Employees can have One Role.
     * Foreign Key : ROLE_ID
     */
    @ManyToOne
    @JoinColumn(name = "ROLE_ID", nullable = false)
    private Role role;

    /*
     * One Employee has One Address.
     * Foreign Key : ADDRESS_ID
     */
    @OneToOne(
            cascade = jakarta.persistence.CascadeType.ALL
    )
    @JoinColumn(name = "ADDRESS_ID")
    private Address address;
    
    /*
     * One Employee can have multiple Attendance records.
     *
     * mappedBy = "employee" because Attendance owns
     * the relationship by storing EMPLOYEE_ID.
     */
    @OneToMany(mappedBy = "employee")
    private List<Attendance> attendances = new ArrayList<>();
    
    /*
     * One Employee can submit multiple Leave Requests.
     *
     * mappedBy = "employee" because LeaveRequest owns
     * the relationship by storing EMPLOYEE_ID.
     */
    @OneToMany(mappedBy = "employee")
    private List<LeaveRequest> leaveRequests = new ArrayList<>();
    
    /*
     * One Employee can work on multiple Projects.
     *
     * mappedBy = "employee" because EmployeeProject
     * owns the relationship.
     */
    @OneToMany(mappedBy = "employee")
    private List<EmployeeProject> employeeProjects = new ArrayList<>();

}