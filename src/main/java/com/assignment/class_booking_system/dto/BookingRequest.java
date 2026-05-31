package com.assignment.class_booking_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull(message = "Parent Id is required")
    private Long parentId;

    @NotNull(message = "Offering Id is required")
    private Long offeringId;
}