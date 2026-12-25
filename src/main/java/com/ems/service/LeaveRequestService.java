package com.ems.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.LeaveRequestDto;
import com.ems.entity.Employee;
import com.ems.entity.LeaveRequest;
import com.ems.enums.LeaveStatus;
import com.ems.exception.BadRequestException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.LeaveRequestMapper;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;

    private final EmployeeRepository employeeRepository;

    private final LeaveRequestMapper leaveRequestMapper;

    /*
     * Apply new leave request.
     */
    public LeaveRequestDto applyLeave(
            LeaveRequestDto dto) {

        Employee employee =
                employeeRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Employee not found"
                                )
                        );

        /*
         * Validate leave dates.
         */
        if (dto.getEndDate().isBefore(dto.getStartDate())) {

            throw new BadRequestException(
                    "End date cannot be before start date."
            );
        }

        LeaveRequest leaveRequest =
                leaveRequestMapper.toEntity(dto);
        leaveRequest.setStatus(LeaveStatus.PENDING);
        leaveRequest.setEmployee(employee);

        long days =
                ChronoUnit.DAYS.between(
                        dto.getStartDate(),
                        dto.getEndDate()
                ) + 1;

        leaveRequest.setNumberOfDays((int) days);

        LeaveRequest savedLeave =
                leaveRequestRepository.save(leaveRequest);

        return leaveRequestMapper.toDto(savedLeave);
    }

    /*
     * Get all leave requests.
     */
    public List<LeaveRequestDto> getAllLeaves() {

        return leaveRequestRepository
                .findAll()
                .stream()
                .map(leaveRequestMapper::toDto)
                .toList();
    }

    /*
     * Get leave request by ID.
     */
    public LeaveRequestDto getLeaveById(
            Long leaveRequestId) {

        LeaveRequest leaveRequest =
                leaveRequestRepository
                        .findById(leaveRequestId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Leave request not found"
                                )
                        );

        return leaveRequestMapper.toDto(leaveRequest);
    }

    /*
     * Update leave status.
     */
    public LeaveRequestDto updateLeaveStatus(
            Long leaveRequestId,
            LeaveStatus status) {

        LeaveRequest leaveRequest =
                leaveRequestRepository
                        .findById(leaveRequestId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Leave request not found"
                                )
                        );

        leaveRequest.setStatus(status);

        LeaveRequest updatedLeave =
                leaveRequestRepository.save(leaveRequest);

        return leaveRequestMapper.toDto(updatedLeave);
    }

    /*
     * Delete leave request.
     */
    public void deleteLeaveRequest(
            Long leaveRequestId) {

        LeaveRequest leaveRequest =
                leaveRequestRepository
                        .findById(leaveRequestId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Leave request not found"
                                )
                        );

        leaveRequestRepository.delete(leaveRequest);
    }

}