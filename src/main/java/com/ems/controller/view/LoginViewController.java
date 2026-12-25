package com.ems.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginViewController {

    /*
     * Redirects the home URL to the login page.
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    /*
     * Displays the login page.
     */
    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

}