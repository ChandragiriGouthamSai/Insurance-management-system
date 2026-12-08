package com.insurance.insurancemanagementsystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
@RequestMapping("/api")
public class HealthController {
    @GetMapping("/health")
    public Map<String, String> checkHealth(){
        return Map.of(
                "application","Insurance Management System","status","Running","version","1.0"
        );
    }

}
