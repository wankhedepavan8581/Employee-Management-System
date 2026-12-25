package com.ems.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/hr")
public class HrViewController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "hr/dashboard";
    }

    @GetMapping("/employees")
    public String employees() {
        return "hr/employees";
    }

    @GetMapping("/attendance")
    public String attendance() {
        return "hr/attendance";
    }

    @GetMapping("/leaves")
    public String leaves() {
        return "hr/leaves";
    }

    @GetMapping("/payroll")
    public String payroll() {
        return "hr/payroll";
    }

    @GetMapping("/profile")
    public String profile() {
        return "hr/profile";
    }

}