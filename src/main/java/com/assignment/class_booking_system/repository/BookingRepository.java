package com.assignment.class_booking_system.repository;

import com.assignment.class_booking_system.entity.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByParent_Id(Long parentId);

    boolean existsByParent_IdAndOffering_Id(
            Long parentId,
            Long offeringId
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           select b
           from Booking b
           where b.parent.id = :parentId
           """)
    List<Booking> lockParentBookings(
            @Param("parentId") Long parentId
    );
}