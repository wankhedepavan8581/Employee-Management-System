package com.ems.entity;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

import com.ems.enums.AttendanceStatus;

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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EMS_ATTENDANCE",uniqueConstraints = {
        @UniqueConstraint(
                columnNames = {
                    "EMPLOYEE_ID",
                    "ATTENDANCE_DATE"
                }
            )
        })
public class Attendance extends BaseEntity {

    @Id
    @SequenceGenerator(
    		   name = "attendance_seq_gen",
            sequenceName = "EMS_ATTENDANCE_SEQ",
            initialValue = 1001,
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "attendance_seq_gen",
            strategy = GenerationType.SEQUENCE
    )
    @Column(name = "ATTENDANCE_ID")
    private Long attendanceId;

    @Column(name = "ATTENDANCE_DATE", nullable = false)
    private LocalDate attendanceDate;

    @Column(name = "CHECK_IN_TIME", nullable = false)
    private LocalTime checkInTime;

    @Column(name = "CHECK_OUT_TIME")
    private LocalTime checkOutTime;

    @Column(name = "WORKING_HOURS")
    private Duration workingHours;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private AttendanceStatus status;

    /*
     * Many Attendance records belong to One Employee.
     * Foreign Key : EMPLOYEE_ID
     */
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;

}