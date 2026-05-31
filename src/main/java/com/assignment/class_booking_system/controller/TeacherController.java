package com.assignment.class_booking_system.controller;

import com.assignment.class_booking_system.dto.*;
import com.assignment.class_booking_system.entity.*;
import com.assignment.class_booking_system.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    public Teacher createTeacher(
            @Valid
            @RequestBody
            CreateTeacherRequest request
    ) {
        return teacherService.createTeacher(
                request
        );
    }

    @PostMapping("/courses")
    public Course createCourse(
            @Valid
            @RequestBody
            CreateCourseRequest request
    ) {
        return teacherService.createCourse(
                request
        );
    }

    @PostMapping("/offerings")
    public Offering createOffering(
            @Valid
            @RequestBody
            CreateOfferingRequest request
    ) {
        return teacherService.createOffering(
                request
        );
    }

    @PostMapping("/sessions")
    public Session addSession(
            @Valid
            @RequestBody
            AddSessionRequest request
    ) {
        return teacherService.addSession(
                request
        );
    }

    @GetMapping("/{teacherId}/offerings")
    public List<Offering> getTeacherOfferings(
            @PathVariable Long teacherId
    ) {
        return teacherService.getTeacherOfferings(
                teacherId
        );
    }
}