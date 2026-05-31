package com.assignment.class_booking_system.service;

import com.assignment.class_booking_system.dto.BookingDetailsResponse;
import com.assignment.class_booking_system.dto.BookingRequest;
import com.assignment.class_booking_system.dto.BookingResponse;
import com.assignment.class_booking_system.dto.CreateParentRequest;
import com.assignment.class_booking_system.entity.Offering;
import com.assignment.class_booking_system.entity.Parent;

import java.util.List;

public interface ParentService {

    BookingResponse bookOffering(
            BookingRequest request
    );

    List<BookingDetailsResponse> getBookings(
            Long parentId
    );

    List<Offering> getAvailableOfferings();

    Parent createParent(
        CreateParentRequest request
    );
}