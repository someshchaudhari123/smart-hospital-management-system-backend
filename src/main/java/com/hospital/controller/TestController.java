package com.hospital.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/patient-data")
    @PreAuthorize("hasRole('PATIENT')")
    public String patient() {
        return "Patient Access";
    }

    @GetMapping("/doctor-data")
    @PreAuthorize("hasRole('DOCTOR')")
    public String doctor() {
        return "Doctor Access";
    }

    @GetMapping("/admin-data")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin() {
        return "Admin Access";
    }
}