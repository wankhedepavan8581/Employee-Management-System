package com.ems.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.entity.Employee;
import com.ems.entity.LeaveRequest;
import com.ems.enums.LeaveStatus;
import com.ems.enums.LeaveType;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    /*
     * Returns all leave requests submitted by an Employee.
     */
    List<LeaveRequest> findByEmployee(Employee employee);

    /*
     * Returns all leave requests having the given status.
     */
    List<LeaveRequest> findByStatus(LeaveStatus status);

    /*
     * Returns all leave requests of a specific leave type.
     */
    List<LeaveRequest> findByLeaveType(LeaveType leaveType);

    /*
     * Returns leave requests submitted by an employee
     * with the given status.
     */
    List<LeaveRequest> findByEmployeeAndStatus(Employee employee, LeaveStatus status);

    /*
     * Returns leave requests whose start date falls
     * between the given dates.
     */
    List<LeaveRequest> findByStartDateBetween(LocalDate startDate, LocalDate endDate);

    /*
     * Dashboard:
     *
     * Returns number of leave requests
     * with given status.
     *
     * Example:
     * PENDING leaves waiting for approval.
     */
    long countByStatus(LeaveStatus status);
}