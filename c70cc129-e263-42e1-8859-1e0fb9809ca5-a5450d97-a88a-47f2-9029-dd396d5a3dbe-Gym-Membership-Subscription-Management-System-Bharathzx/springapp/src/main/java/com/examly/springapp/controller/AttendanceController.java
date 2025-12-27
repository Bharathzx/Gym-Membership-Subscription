package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    
    @RequestMapping("/{id}")
    public String getAttendance(@PathVariable Long id) {
        return "attendance";
    }
}