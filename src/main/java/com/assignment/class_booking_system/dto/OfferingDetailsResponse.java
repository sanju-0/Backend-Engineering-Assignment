package com.assignment.class_booking_system.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OfferingDetailsResponse {

    private Long offeringId;

    private String offeringName;

    private String courseName;

    private List<SessionResponse> sessions;
}