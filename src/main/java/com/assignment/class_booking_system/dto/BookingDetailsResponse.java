package com.assignment.class_booking_system.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingDetailsResponse {

    private Long bookingId;

    private Long offeringId;

    private String offeringName;

    private String bookedAt;
}