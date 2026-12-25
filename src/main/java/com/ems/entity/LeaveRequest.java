package com.ems.entity;

import java.time.LocalDate;

import com.ems.enums.LeaveStatus;
import com.ems.enums.LeaveType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_LEAVE_REQUEST")
public class LeaveRequest extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "ems_seq_gen",
            sequenceName = "EMS_LEAVE_SEQ",
            initialValue = 5001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "ems_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "LEAVE_REQUEST_ID")
    private Long leaveRequestId;

    @Enumerated(EnumType.STRING)
    @Column(name = "LEAVE_TYPE", nullable = false)
    private LeaveType leaveType;

    @Column(name = "START_DATE", nullable = false)
    private LocalDate startDate;

    @Column(name = "END_DATE", nullable = false)
    private LocalDate endDate;

    @Column(name = "NO_OF_DAYS", nullable = false)
    private Integer numberOfDays;

    @Column(name = "REASON", nullable = false, length = 500)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private LeaveStatus status;

    /*
     * Many Leave Requests belong to One Employee.
     * Foreign Key : EMPLOYEE_ID
     */
    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;

}