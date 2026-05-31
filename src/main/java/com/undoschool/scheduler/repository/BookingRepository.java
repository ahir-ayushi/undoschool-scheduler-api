package com.undoschool.scheduler.repository;

import com.undoschool.scheduler.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByParentId(Long parentId);
    boolean existsByParentIdAndOfferingId(Long parentId, Long offeringId);
}