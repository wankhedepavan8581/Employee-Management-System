package com.ems.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardSummaryDto {

    private Long totalEmployees;

    private Long totalDepartments;

    private Long totalPendingLeaves;

    private Long todayAttendance;

}