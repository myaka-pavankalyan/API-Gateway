package com.example.api_gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class GatewayFallbackController {

    @RequestMapping("/fallback/employee")
    public ResponseEntity<Map<String, String>>
    employeeFallback() {

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "service", "Employee Service",
                        "status", "UNAVAILABLE",
                        "message",
                        "Employee Service is temporarily unavailable. Please try again later."
                ));
    }

    @RequestMapping("/fallback/department")
    public ResponseEntity<Map<String, String>>
    departmentFallback() {

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "service", "Department Service",
                        "status", "UNAVAILABLE",
                        "message",
                        "Department Service is temporarily unavailable. Please try again later."
                ));
    }
}
