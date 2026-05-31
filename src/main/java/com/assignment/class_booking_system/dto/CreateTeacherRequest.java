package com.assignment.class_booking_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTeacherRequest {

    @NotBlank(message = "Teacher name is required")
    private String name;

    @NotBlank(message = "Timezone is required")
    private String timezone;
}