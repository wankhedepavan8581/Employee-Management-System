package com.ems.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminViewController {

    /*
     * Admin Dashboard
     */
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    /*
     * Add Employee Page
     */
    @GetMapping("/employees/add")
    public String addEmployee() {

        return "admin/add-employee";

    }
    /*
     * Employee Management
     */
    @GetMapping("/employees")
    public String employees() {
        return "admin/employees";
    }

    /*
     * Department Management
     */
    @GetMapping("/departments")
    public String departments() {
        return "admin/departments";
    }

    /*
     * Role Management
     */
    @GetMapping("/roles")
    public String roles() {
        return "admin/roles";
    }

    /*
     * Attendance Management
     */
    @GetMapping("/attendance")
    public String attendance() {
        return "admin/attendance";
    }

    /*
     * Leave Management
     */
    @GetMapping("/leaves")
    public String leaves() {
        return "admin/leaves";
    }

    /*
     * Salary Management
     */
    @GetMapping("/salary")
    public String salary() {
        return "admin/salary";
    }

    /*
     * Payroll Management
     */
    @GetMapping("/payroll")
    public String payroll() {
        return "admin/payroll";
    }

    /*
     * Admin Profile
     */
    @GetMapping("/profile")
    public String profile() {
        return "admin/profile";
    }

}