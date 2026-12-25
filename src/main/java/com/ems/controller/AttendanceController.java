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

import com.ems.dto.AttendanceDto;
import com.ems.dto.CheckoutRequestDto;
import com.ems.service.AttendanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/attendances")
@RequiredArgsConstructor
public class AttendanceController {



    private final AttendanceService attendanceService;





    /*
     * Create Attendance.
     *
     * POST:
     * /api/attendances
     *
     * Request Body:
     *
     * {
     *   "attendanceDate":"2026-07-29",
     *   "checkInTime":"09:30:00",
     *   "status":"PRESENT",
     *   "employeeId":101
     * }
     */
    @PostMapping
    public ResponseEntity<AttendanceDto> createAttendance(
    		 @Valid
            @RequestBody AttendanceDto attendanceDto) {



        AttendanceDto savedAttendance =
                attendanceService.createAttendance(attendanceDto);



        return new ResponseEntity<>(
                savedAttendance,
                HttpStatus.CREATED
        );

    }





    /*
     * Get all attendance records.
     *
     * GET:
     * /api/attendances
     */
    @GetMapping
    public ResponseEntity<List<AttendanceDto>> getAllAttendance(){



        return ResponseEntity.ok(
                attendanceService.getAllAttendance()
        );

    }





    /*
     * Get Attendance by ID.
     *
     * GET:
     * /api/attendances/{attendanceId}
     */
    @GetMapping("/{attendanceId}")
    public ResponseEntity<AttendanceDto> getAttendanceById(
            @PathVariable Long attendanceId) {



        return ResponseEntity.ok(
                attendanceService.getAttendanceById(attendanceId)
        );

    }





    /*
     * Update employee checkout time.
     *
     * PATCH:
     *
     * /api/attendances/{attendanceId}/checkout
     *
     * Example:
     *
     * {
     *    "checkOutTime":"18:30:00"
     * }
     */
@PatchMapping("/{attendanceId}/checkout")
public ResponseEntity<AttendanceDto> updateCheckout(
        @PathVariable Long attendanceId,
        @Valid
        @RequestBody CheckoutRequestDto requestDto) {

    return ResponseEntity.ok(
            attendanceService.updateCheckout(
                    attendanceId,
                    requestDto.getCheckOutTime()
            )
    );
}



    /*
     * Delete Attendance.
     *
     * DELETE:
     *
     * /api/attendances/{attendanceId}
     */
    @DeleteMapping("/{attendanceId}")
    public ResponseEntity<String> deleteAttendance(
            @PathVariable Long attendanceId) {



        attendanceService.deleteAttendance(attendanceId);



        return ResponseEntity.ok(
                "Attendance deleted successfully"
        );

    }


}