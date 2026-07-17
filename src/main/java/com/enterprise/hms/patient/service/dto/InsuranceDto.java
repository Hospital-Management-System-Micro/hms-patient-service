package com.enterprise.hms.patient.service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record InsuranceDto(
    @NotNull(message = "Status cannot be null")
    @Size(min = 2, max = 20)
    String status,
    
    String additionalData
) {}
