package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {
    
    @RequestMapping("/{id}")
    public String getMembership(@PathVariable Long id) {
        return "membership";
    }
}