package com.assignment.class_booking_system.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SessionCreatedResponse {

    private Long sessionId;
    private Long offeringId;
    private String startTime;
    private String endTime;
}
