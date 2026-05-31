package com.assignment.class_booking_system.controller;

import com.assignment.class_booking_system.dto.BookingDetailsResponse;
import com.assignment.class_booking_system.dto.BookingRequest;
import com.assignment.class_booking_system.dto.BookingResponse;
import com.assignment.class_booking_system.entity.Offering;
import com.assignment.class_booking_system.service.ParentService;
import com.assignment.class_booking_system.dto.CreateParentRequest;
import com.assignment.class_booking_system.entity.Parent;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parents")
@RequiredArgsConstructor
public class ParentController {

    private final ParentService parentService;

    @GetMapping("/offerings")
    public List<Offering> getOfferings() {
        return parentService
                .getAvailableOfferings();
    }

    @PostMapping("/book")
    public BookingResponse bookOffering(
            @Valid
            @RequestBody
            BookingRequest request
    ) {

        return parentService
                .bookOffering(request);
    }

    @GetMapping("/{parentId}/bookings")
    public List<BookingDetailsResponse> getBookings(
            @PathVariable Long parentId
    ) {

        return parentService
                .getBookings(parentId);
    }

    @PostMapping
public Parent createParent(
        @Valid
        @RequestBody
        CreateParentRequest request
) {

    return parentService
            .createParent(request);
}
}