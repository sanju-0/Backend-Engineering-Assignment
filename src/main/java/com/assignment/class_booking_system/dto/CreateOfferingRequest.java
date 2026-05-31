package com.assignment.class_booking_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOfferingRequest {

    @NotBlank(message = "Offering name is required")
    private String name;

    @NotNull(message = "Teacher Id is required")
    private Long teacherId;

    @NotNull(message = "Course Id is required")
    private Long courseId;
}