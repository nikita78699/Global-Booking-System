package com.globalbooking.services;

import com.globalbooking.dtos.BookingRequest;
import com.globalbooking.entities.Booking;
import com.globalbooking.entities.ParentUser;
import com.globalbooking.entities.Session;
import com.globalbooking.entities.Offering;
import com.globalbooking.repositories.BookingRepository;
import com.globalbooking.repositories.ParentRepository;
import com.globalbooking.repositories.SessionRepository;
import com.globalbooking.repositories.OfferingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ParentRepository parentRepository;
    private final SessionRepository sessionRepository;
    private final OfferingRepository offeringRepository;

    public BookingService(BookingRepository bookingRepository, ParentRepository parentRepository, SessionRepository sessionRepository, OfferingRepository offeringRepository) {
        this.bookingRepository = bookingRepository;
        this.parentRepository = parentRepository;
        this.sessionRepository = sessionRepository;
        this.offeringRepository = offeringRepository;
    }

    /**
     * Book an offering for a parent. This method uses a pessimistic lock on existing bookings for the parent
     * to serialize concurrent booking attempts and prevent overlapping bookings.
     */
    @Transactional
    public Booking bookOffering(Long parentId, BookingRequest req) {
        ParentUser parent = parentRepository.findById(parentId).orElseThrow(() -> new IllegalArgumentException("Parent not found"));

        // lock parent's bookings (serialize concurrent booking attempts)
        List<Booking> existing = bookingRepository.findByParentIdForUpdate(parentId);

        Offering offering = offeringRepository.findById(req.getOfferingId()).orElseThrow(() -> new IllegalArgumentException("Offering not found"));

        // gather sessions for offering being booked
        List<Session> targetSessions = sessionRepository.findByOfferingId(offering.getId());
        if (targetSessions.isEmpty()) throw new IllegalArgumentException("Offering has no sessions");

        // gather sessions for parent's existing bookings
        for (Booking b : existing) {
            List<Session> bookedSessions = sessionRepository.findByOfferingId(b.getOffering().getId());
            for (Session bs : bookedSessions) {
                for (Session ts : targetSessions) {
                    if (overlap(bs.getStartTime(), bs.getEndTime(), ts.getStartTime(), ts.getEndTime())) {
                        throw new IllegalStateException("Time conflict with existing booking id=" + b.getId());
                    }
                }
            }
        }

        Booking booking = new Booking();
        booking.setParent(parent);
        booking.setOffering(offering);
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsForParent(Long parentId) {
        return bookingRepository.findByParentId(parentId);
    }

    private boolean overlap(Instant aStart, Instant aEnd, Instant bStart, Instant bEnd) {
        return aStart.isBefore(bEnd) && bStart.isBefore(aEnd);
    }
}
