package com.ems.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Attendance;
import com.ems.entity.Employee;
import com.ems.enums.AttendanceStatus;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {


    /*
     * Returns all attendance records of a specific employee.
     */
    List<Attendance> findByEmployee(Employee employee);



    /*
     * Returns attendance records for a specific date.
     */
    List<Attendance> findByAttendanceDate(LocalDate attendanceDate);



    /*
     * Returns attendance records based on attendance status.
     */
    List<Attendance> findByStatus(AttendanceStatus status);



    /*
     * Returns attendance of an employee for a specific date.
     */
    List<Attendance> findByEmployeeAndAttendanceDate(
            Employee employee,
            LocalDate attendanceDate
    );



    /*
     * Returns attendance records between two dates.
     */
    List<Attendance> findByAttendanceDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );



    /*
     * Dashboard:
     *
     * Counts employees by date and attendance status.
     *
     * Example:
     * Today -> PRESENT employees count
     * Today -> ABSENT employees count
     */
    long countByAttendanceDateAndStatus(
            LocalDate attendanceDate,
            AttendanceStatus status
    );

}