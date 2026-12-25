package com.ems.service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.AttendanceDto;
import com.ems.entity.Attendance;
import com.ems.entity.Employee;
import com.ems.exception.BadRequestException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.AttendanceMapper;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final EmployeeRepository employeeRepository;

    private final AttendanceMapper attendanceMapper;

    /*
     * Create attendance record.
     */
    public AttendanceDto createAttendance(
            AttendanceDto dto) {

        Employee employee =
                employeeRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        Attendance attendance =
                attendanceMapper.toEntity(dto);

        attendance.setEmployee(employee);

        /*
         * Calculate working hours.
         */
        if (attendance.getCheckInTime() != null
                && attendance.getCheckOutTime() != null) {

            if (attendance.getCheckOutTime()
                    .isBefore(attendance.getCheckInTime())) {

                throw new BadRequestException(
                        "Check-out time cannot be before check-in time."
                );
            }

            Duration duration =
                    Duration.between(
                            attendance.getCheckInTime(),
                            attendance.getCheckOutTime()
                    );

            attendance.setWorkingHours(duration);
        }

        Attendance savedAttendance =
                attendanceRepository.save(attendance);

        return attendanceMapper.toDto(savedAttendance);
    }

    /*
     * Get all attendance records.
     */
    public List<AttendanceDto> getAllAttendance() {

        return attendanceRepository
                .findAll()
                .stream()
                .map(attendanceMapper::toDto)
                .toList();
    }

    /*
     * Get attendance by ID.
     */
    public AttendanceDto getAttendanceById(
            Long attendanceId) {

        Attendance attendance =
                attendanceRepository
                        .findById(attendanceId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Attendance not found"
                                )
                        );

        return attendanceMapper.toDto(attendance);
    }

    /*
     * Update checkout time.
     */
    public AttendanceDto updateCheckout(
            Long attendanceId,
            LocalTime checkOutTime) {

        Attendance attendance =
                attendanceRepository
                        .findById(attendanceId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Attendance not found"
                                )
                        );

        if (checkOutTime.isBefore(attendance.getCheckInTime())) {

            throw new BadRequestException(
                    "Check-out time cannot be before check-in time."
            );
        }

        attendance.setCheckOutTime(checkOutTime);

        Duration duration =
                Duration.between(
                        attendance.getCheckInTime(),
                        checkOutTime
                );

        attendance.setWorkingHours(duration);

        Attendance updatedAttendance =
                attendanceRepository.save(attendance);

        return attendanceMapper.toDto(updatedAttendance);
    }

    /*
     * Delete attendance record.
     */
    public void deleteAttendance(Long attendanceId) {

        Attendance attendance =
                attendanceRepository
                        .findById(attendanceId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Attendance not found"
                                )
                        );

        attendanceRepository.delete(attendance);
    }

}