package com.assignment.class_booking_system.service;

import com.assignment.class_booking_system.dto.*;
import com.assignment.class_booking_system.entity.*;

import java.util.List;

public interface TeacherService {

    Teacher createTeacher(CreateTeacherRequest request);

    Course createCourse(CreateCourseRequest request);

    Offering createOffering(CreateOfferingRequest request);

    Session addSession(AddSessionRequest request);

    List<Offering> getTeacherOfferings(Long teacherId);
}