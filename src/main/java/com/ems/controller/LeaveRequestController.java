package com.ems.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.LeaveRequestDto;
import com.ems.enums.LeaveStatus;
import com.ems.service.LeaveRequestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveRequestController {



    private final LeaveRequestService leaveRequestService;





    /*
     * Apply new leave request.
     *
     * POST:
     *
     * /api/leaves
     *
     * Example Request:
     *
     * {
     *   "leaveType":"SICK",
     *   "startDate":"2026-08-01",
     *   "endDate":"2026-08-03",
     *   "reason":"Medical issue",
     *   "employeeId":101
     * }
     */
    @PostMapping
    public ResponseEntity<LeaveRequestDto> applyLeave(
    		 @Valid
            @RequestBody LeaveRequestDto leaveRequestDto) {



        LeaveRequestDto savedLeave =
                leaveRequestService
                .applyLeave(leaveRequestDto);



        return new ResponseEntity<>(
                savedLeave,
                HttpStatus.CREATED
        );

    }





    /*
     * Get all leave requests.
     *
     * GET:
     *
     * /api/leaves
     */
    @GetMapping
    public ResponseEntity<List<LeaveRequestDto>> getAllLeaves(){



        return ResponseEntity.ok(
                leaveRequestService
                .getAllLeaves()
        );

    }





    /*
     * Get leave request by ID.
     *
     * GET:
     *
     * /api/leaves/{leaveRequestId}
     */
    @GetMapping("/{leaveRequestId}")
    public ResponseEntity<LeaveRequestDto> getLeaveById(
            @PathVariable Long leaveRequestId) {



        return ResponseEntity.ok(
                leaveRequestService
                .getLeaveById(leaveRequestId)
        );

    }





    /*
     * Update leave status.
     *
     * PATCH:
     *
     * /api/leaves/{leaveRequestId}/status
     *
     * Example:
     *
     * APPROVED
     *
     * REJECTED
     */
    @PatchMapping("/{leaveRequestId}/status")
    public ResponseEntity<LeaveRequestDto> updateLeaveStatus(
    		 @Valid
            @PathVariable Long leaveRequestId,
            @RequestBody LeaveStatus status) {



        return ResponseEntity.ok(
                leaveRequestService
                .updateLeaveStatus(
                        leaveRequestId,
                        status
                )
        );

    }





    /*
     * Delete leave request.
     *
     * DELETE:
     *
     * /api/leaves/{leaveRequestId}
     */
    @DeleteMapping("/{leaveRequestId}")
    public ResponseEntity<String> deleteLeaveRequest(
            @PathVariable Long leaveRequestId) {



        leaveRequestService
        .deleteLeaveRequest(leaveRequestId);



        return ResponseEntity.ok(
                "Leave request deleted successfully"
        );

    }


}
