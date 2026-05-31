package com.assignment.class_booking_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

@Data
public class AddSessionRequest {

    @NotNull(message = "Offering Id is required")
    private Long offeringId;

    @NotNull(message = "Start time is required")
    private Instant startTime;

    @NotNull(message = "End time is required")
    private Instant endTime;
}