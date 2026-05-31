package com.assignment.class_booking_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateParentRequest {

    @NotBlank(message = "Parent name is required")
    private String name;

    @NotBlank(message = "Timezone is required")
    private String timezone;
}