package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.AttendanceDto;
import com.ems.entity.Attendance;

@Component
public class AttendanceMapper {


    /*
     * Converts Attendance Entity to AttendanceDto.
     *
     * Used when sending attendance details
     * from backend to frontend.
     */
    public AttendanceDto toDto(Attendance attendance) {


        if(attendance == null) {
            return null;
        }


        return AttendanceDto.builder()

                .attendanceId(attendance.getAttendanceId())

                .attendanceDate(attendance.getAttendanceDate())

                .checkInTime(attendance.getCheckInTime())

                .checkOutTime(attendance.getCheckOutTime())

                .status(attendance.getStatus())


                /*
                 * Convert Employee object into employeeId.
                 *
                 * DTO does not expose complete Employee object.
                 */
                .employeeId(
                        attendance.getEmployee() != null
                        ? attendance.getEmployee().getEmployeeId()
                        : null
                )


                .build();

    }



    /*
     * Converts AttendanceDto to Attendance Entity.
     *
     * Employee relationship is not set here.
     *
     * Because DTO contains only employeeId,
     * but Entity requires Employee object.
     *
     * Service layer will fetch Employee
     * and set:
     *
     * attendance.setEmployee(employee);
     */
    public Attendance toEntity(AttendanceDto dto) {


        if(dto == null) {
            return null;
        }


        Attendance attendance = new Attendance();


        attendance.setAttendanceDate(
                dto.getAttendanceDate()
        );


        attendance.setCheckInTime(
                dto.getCheckInTime()
        );


        attendance.setCheckOutTime(
                dto.getCheckOutTime()
        );


        attendance.setStatus(
                dto.getStatus()
        );


        return attendance;

    }

}