package com.enterprise.hms.patient.service.controller;

import com.enterprise.hms.patient.service.dto.PatientDto;
import com.enterprise.hms.patient.service.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'SYSTEM')")
    public ResponseEntity<Void> create(@Valid @RequestBody PatientDto request) {
        // Logic implemented here
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_read')")
    public ResponseEntity<Void> getAll() {
        return ResponseEntity.ok().build();
    }
}
