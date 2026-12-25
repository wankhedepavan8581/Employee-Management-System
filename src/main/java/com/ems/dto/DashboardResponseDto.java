package com.ems.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponseDto {


    /*
     * Total number of employees in EMS.
     */
    private long totalEmployees;



    /*
     * Total number of departments.
     */
    private long totalDepartments;



    /*
     * Total number of roles.
     */
    private long totalRoles;



    /*
     * Total projects created.
     */
    private long totalProjects;



    /*
     * Currently active projects.
     */
    private long activeProjects;



    /*
     * Total payroll records generated.
     */
    private long totalPayrolls;



    /*
     * Leaves waiting for approval.
     */
    private long pendingLeaves;



    /*
     * Employees present today.
     */
    private long presentToday;



    /*
     * Employees absent today.
     */
    private long absentToday;

}