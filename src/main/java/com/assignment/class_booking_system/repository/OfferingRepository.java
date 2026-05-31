package com.assignment.class_booking_system.repository;

import com.assignment.class_booking_system.entity.Offering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfferingRepository extends JpaRepository<Offering, Long> {

    List<Offering> findByTeacher_Id(Long teacherId);
}