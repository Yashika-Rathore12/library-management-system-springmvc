package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.lms.entity.Admin;
import com.lms.service.AdminService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 1. Open Login Page
    @GetMapping("/login")
    public String openLoginPage() {

        return "admin-login";
    }

    // 2. Login Validation
    @PostMapping("/authenticate")
    public String authenticateAdmin(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model) {

        Admin admin = adminService.loginAdmin(email, password);

        if (admin != null) {
            model.addAttribute("admin", admin);
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");
        return "admin-login";
    }

    // 3. Dashboard Page
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        return "admin-dashboard";
    }

    // 4. Logout
    @GetMapping("/logout")
    public String logout() {

        return "redirect:/admin/login";
    }
}