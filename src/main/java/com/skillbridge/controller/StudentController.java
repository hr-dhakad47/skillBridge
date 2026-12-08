package com.skillbridge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping("/dashboard")
    public Map<String, String> studentDashboard() {
        return Map.of(
                "message", "Welcome to Student Dashboard!",
                "role", "STUDENT"
        );
    }
}