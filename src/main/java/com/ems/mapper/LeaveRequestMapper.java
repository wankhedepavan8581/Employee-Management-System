package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.LeaveRequestDto;
import com.ems.entity.LeaveRequest;


@Component
public class LeaveRequestMapper {



    /*
     * Converts LeaveRequest Entity to LeaveRequestDto.
     *
     * Used when sending leave details
     * from backend to frontend.
     */
    public LeaveRequestDto toDto(LeaveRequest leaveRequest) {


        if(leaveRequest == null) {
            return null;
        }


        return LeaveRequestDto.builder()

                .leaveRequestId(
                        leaveRequest.getLeaveRequestId()
                )


                .leaveType(
                        leaveRequest.getLeaveType()
                )


                .startDate(
                        leaveRequest.getStartDate()
                )


                .endDate(
                        leaveRequest.getEndDate()
                )


                .reason(
                        leaveRequest.getReason()
                )


                .status(
                        leaveRequest.getStatus()
                )


                /*
                 * Convert Employee object into employeeId.
                 *
                 * DTO should not expose complete Employee entity.
                 */
                .employeeId(
                        leaveRequest.getEmployee() != null
                        ? leaveRequest.getEmployee().getEmployeeId()
                        : null
                )


                .build();

    }




    /*
     * Converts LeaveRequestDto to LeaveRequest Entity.
     *
     * Employee relationship is not set here.
     *
     * Service layer will fetch Employee
     * using employeeId and set:
     *
     * leaveRequest.setEmployee(employee);
     */
    public LeaveRequest toEntity(LeaveRequestDto dto) {


        if(dto == null) {
            return null;
        }


        LeaveRequest leaveRequest = new LeaveRequest();


        leaveRequest.setLeaveType(
                dto.getLeaveType()
        );


        leaveRequest.setStartDate(
                dto.getStartDate()
        );


        leaveRequest.setEndDate(
                dto.getEndDate()
        );


        leaveRequest.setReason(
                dto.getReason()
        );


        leaveRequest.setStatus(
                dto.getStatus()
        );


        return leaveRequest;

    }

}