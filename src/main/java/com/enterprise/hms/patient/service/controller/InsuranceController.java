package com.enterprise.hms.patient.service.controller;

import com.enterprise.hms.patient.service.dto.InsuranceDto;
import com.enterprise.hms.patient.service.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/insurances")
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService service;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody InsuranceDto request) {
        // Stub: convert DTO to Entity and call service
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Void> getAll() {
        // Stub: call service and return mapped DTOs
        return ResponseEntity.ok().build();
    }
}
