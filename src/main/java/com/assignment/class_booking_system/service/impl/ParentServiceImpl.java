package com.assignment.class_booking_system.service.impl;

import com.assignment.class_booking_system.dto.BookingDetailsResponse;
import com.assignment.class_booking_system.dto.BookingRequest;
import com.assignment.class_booking_system.dto.BookingResponse;
import com.assignment.class_booking_system.dto.CreateParentRequest;
import com.assignment.class_booking_system.entity.*;
import com.assignment.class_booking_system.exception.BookingConflictException;
import com.assignment.class_booking_system.exception.ResourceNotFoundException;
import com.assignment.class_booking_system.repository.*;
import com.assignment.class_booking_system.service.ParentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {

    private final ParentRepository parentRepository;
    private final OfferingRepository offeringRepository;
    private final BookingRepository bookingRepository;
    private final SessionRepository sessionRepository;

    @Override
    public List<Offering> getAvailableOfferings() {
        return offeringRepository.findAll();
    }

    @Override
public List<BookingDetailsResponse> getBookings(
        Long parentId
)
{
    return bookingRepository
            .findByParent_Id(parentId)
            .stream()
            .map(booking ->
                    BookingDetailsResponse
                            .builder()
                            .bookingId(
                                    booking.getId())
                            .offeringId(
                                    booking.getOffering()
                                            .getId())
                            .offeringName(
                                    booking.getOffering()
                                            .getName())
                            .bookedAt(
                                    booking.getBookedAt()
                                            .toString())
                            .build()
            )
            .toList();
}

    @Override
    @Transactional
    public BookingResponse bookOffering(
            BookingRequest request
    ) {

        Parent parent =
                parentRepository.findById(
                                request.getParentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Parent not found"));

        Offering offering =
                offeringRepository.findById(
                                request.getOfferingId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Offering not found"));

        if (bookingRepository
                .existsByParent_IdAndOffering_Id(
                        parent.getId(),
                        offering.getId())) {

            throw new BookingConflictException(
                    "Offering already booked"
            );
        }

        bookingRepository.lockParentBookings(
                parent.getId()
        );

        validateConflicts(
                parent.getId(),
                offering.getId()
        );

        Booking booking = Booking.builder()
                .parent(parent)
                .offering(offering)
                .bookedAt(Instant.now())
                .build();

        Booking saved =
                bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(saved.getId())
                .parentId(parent.getId())
                .offeringId(offering.getId())
                .message("Booking successful")
                .build();
    }

    private void validateConflicts(
            Long parentId,
            Long newOfferingId
    ) {

        List<Booking> existingBookings =
                bookingRepository.findByParent_Id(
                        parentId
                );

        List<Session> newSessions =
                sessionRepository.findByOfferingId(
                        newOfferingId
                );

        for (Booking booking : existingBookings) {

            List<Session> existingSessions =
                    sessionRepository.findByOfferingId(
                            booking.getOffering()
                                    .getId()
                    );

            for (Session existing : existingSessions) {

                for (Session incoming :
                        newSessions) {

                    boolean overlap =
                            incoming.getStartTime()
                                    .isBefore(
                                            existing.getEndTime())
                                    &&
                                    incoming.getEndTime()
                                            .isAfter(
                                                    existing.getStartTime());

                    if (overlap) {

                        throw new BookingConflictException(
                                "Schedule conflict detected"
                        );
                    }
                }
            }
        }
    }

    @Override
public Parent createParent(
        CreateParentRequest request
) {

    Parent parent = Parent.builder()
            .name(request.getName())
            .timezone(request.getTimezone())
            .build();

    return parentRepository.save(parent);
}
}