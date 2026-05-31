package com.assignment.class_booking_system.service.impl;

import com.assignment.class_booking_system.dto.*;
import com.assignment.class_booking_system.entity.*;
import com.assignment.class_booking_system.exception.*;
import com.assignment.class_booking_system.repository.*;
import com.assignment.class_booking_system.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final OfferingRepository offeringRepository;
    private final SessionRepository sessionRepository;

    @Override
    public Teacher createTeacher(
            CreateTeacherRequest request
    ) {

        Teacher teacher = Teacher.builder()
                .name(request.getName())
                .timezone(request.getTimezone())
                .build();

        return teacherRepository.save(teacher);
    }

    @Override
    public Course createCourse(
            CreateCourseRequest request
    ) {

        Course course = Course.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        return courseRepository.save(course);
    }

    @Override
    public Offering createOffering(
            CreateOfferingRequest request
    ) {

        Teacher teacher =
                teacherRepository.findById(
                                request.getTeacherId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Teacher not found"));

        Course course =
                courseRepository.findById(
                                request.getCourseId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Course not found"));

        Offering offering = Offering.builder()
                .name(request.getName())
                .teacher(teacher)
                .course(course)
                .build();

        return offeringRepository.save(offering);
    }

    @Override
public Session addSession(
        AddSessionRequest request
) {

    if (request.getEndTime()
            .isBefore(request.getStartTime())) {

        throw new InvalidSessionException(
                "End time must be after start time");
    }

    if (request.getStartTime()
            .isBefore(Instant.now())) {

        throw new InvalidSessionException(
                "Cannot create past session");
    }

    Offering offering =
            offeringRepository.findById(
                            request.getOfferingId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Offering not found"));

    // Duplicate Session Validation
    List<Session> existingSessions =
            sessionRepository.findByOfferingId(
                    offering.getId()
            );

    for (Session existing : existingSessions) {

        boolean duplicate =
                existing.getStartTime()
                        .equals(request.getStartTime())
                &&
                existing.getEndTime()
                        .equals(request.getEndTime());

        if (duplicate) {

            throw new InvalidSessionException(
                    "Duplicate session already exists"
            );
        }

        boolean overlap =
        request.getStartTime()
                .isBefore(existing.getEndTime())
        &&
        request.getEndTime()
                .isAfter(existing.getStartTime());
        
        if (overlap) {
    throw new InvalidSessionException(
            "Session overlaps with an existing session"
    );
}
    }

    

    Session session = Session.builder()
            .offering(offering)
            .startTime(request.getStartTime())
            .endTime(request.getEndTime())
            .build();

    return sessionRepository.save(session);
}

    @Override
    public List<Offering> getTeacherOfferings(
            Long teacherId
    ) {
        return offeringRepository.findByTeacher_Id(
                teacherId
        );
    }
}