package com.ems.service;


import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.ems.dto.DashboardResponseDto;
import com.ems.enums.AttendanceStatus;
import com.ems.enums.LeaveStatus;
import com.ems.enums.ProjectStatus;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.PayrollRepository;
import com.ems.repository.ProjectRepository;
import com.ems.repository.RoleRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DashboardService {


    private final EmployeeRepository employeeRepository;

    private final DepartmentRepository departmentRepository;

    private final RoleRepository roleRepository;

    private final ProjectRepository projectRepository;

    private final PayrollRepository payrollRepository;

    private final LeaveRequestRepository leaveRequestRepository;

    private final AttendanceRepository attendanceRepository;



    /*
     * Returns complete dashboard summary.
     */
    public DashboardResponseDto getDashboardSummary() {


        long totalEmployees =
                employeeRepository.count();



        long totalDepartments =
                departmentRepository.count();



        long totalRoles =
                roleRepository.count();



        long totalProjects =
                projectRepository.count();



        long activeProjects =
                projectRepository
                .countByStatus(ProjectStatus.IN_PROGRESS);



        long totalPayrolls =
                payrollRepository.count();



        long pendingLeaves =
                leaveRequestRepository
                .countByStatus(LeaveStatus.PENDING);



        LocalDate today =
                LocalDate.now();



        long presentToday =
                attendanceRepository
                .countByAttendanceDateAndStatus(
                        today,
                        AttendanceStatus.PRESENT
                );



        long absentToday =
                attendanceRepository
                .countByAttendanceDateAndStatus(
                        today,
                        AttendanceStatus.ABSENT
                );



        return DashboardResponseDto
                .builder()

                .totalEmployees(totalEmployees)

                .totalDepartments(totalDepartments)

                .totalRoles(totalRoles)

                .totalProjects(totalProjects)

                .activeProjects(activeProjects)

                .totalPayrolls(totalPayrolls)

                .pendingLeaves(pendingLeaves)

                .presentToday(presentToday)

                .absentToday(absentToday)

                .build();
    }

}