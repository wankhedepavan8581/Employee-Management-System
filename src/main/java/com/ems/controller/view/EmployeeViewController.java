
package com.ems.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/employee")
public class EmployeeViewController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "employee/dashboard";
    }

    @GetMapping("/attendance")
    public String attendance() {
        return "employee/attendance";
    }

    @GetMapping("/leave")
    public String leave() {
        return "employee/leave";
    }

    @GetMapping("/salary")
    public String salary() {
        return "employee/salary";
    }

    @GetMapping("/payroll")
    public String payroll() {
        return "employee/payroll";
    }

    @GetMapping("/profile")
    public String profile() {
        return "employee/profile";
    }

}