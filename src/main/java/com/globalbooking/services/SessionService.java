package com.globalbooking.services;

import com.globalbooking.dtos.CreateSessionRequest;
import com.globalbooking.entities.Offering;
import com.globalbooking.entities.Session;
import com.globalbooking.repositories.OfferingRepository;
import com.globalbooking.repositories.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.time.Instant;

@Service
public class SessionService {
    private final OfferingRepository offeringRepository;
    private final SessionRepository sessionRepository;

    public SessionService(OfferingRepository offeringRepository, SessionRepository sessionRepository) {
        this.offeringRepository = offeringRepository;
        this.sessionRepository = sessionRepository;
    }

    @Transactional
    public Session addSession(Long offeringId, CreateSessionRequest req) {
        Offering offering = offeringRepository.findById(offeringId).orElseThrow(() -> new IllegalArgumentException("Offering not found"));
        try {
            OffsetDateTime startOffset = OffsetDateTime.parse(req.getStart());
            OffsetDateTime endOffset = OffsetDateTime.parse(req.getEnd());

            // Normalize to UTC Instants
            Instant startInstant = startOffset.toInstant();
            Instant endInstant = endOffset.toInstant();

            if (!endInstant.isAfter(startInstant)) throw new IllegalArgumentException("end must be after start");

            Session s = new Session();
            s.setOffering(offering);
            s.setStartTime(startInstant);
            s.setEndTime(endInstant);
            return sessionRepository.save(s);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid ISO datetime format with timezone", ex);
        }
    }
}
