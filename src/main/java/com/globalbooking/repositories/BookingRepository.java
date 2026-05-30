package com.globalbooking.repositories;

import com.globalbooking.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Booking b join fetch b.offering o where b.parent.id = :parentId")
    List<Booking> findByParentIdForUpdate(Long parentId);

    List<Booking> findByParentId(Long parentId);
}
