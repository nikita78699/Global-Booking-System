package com.globalbooking.controllers;

import com.globalbooking.dtos.CreateOfferingRequest;
import com.globalbooking.dtos.CreateSessionRequest;
import com.globalbooking.entities.Offering;
import com.globalbooking.entities.Session;
import com.globalbooking.services.OfferingService;
import com.globalbooking.services.SessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TeacherController {
    private final OfferingService offeringService;
    private final SessionService sessionService;

    public TeacherController(OfferingService offeringService, SessionService sessionService) {
        this.offeringService = offeringService;
        this.sessionService = sessionService;
    }

    @PostMapping("/teachers/{teacherId}/offerings")
    public ResponseEntity<Offering> createOffering(@PathVariable Long teacherId, @RequestBody CreateOfferingRequest req) {
        Offering o = offeringService.createOffering(teacherId, req);
        return ResponseEntity.ok(o);
    }

    @PostMapping("/offerings/{offeringId}/sessions")
    public ResponseEntity<Session> addSession(@PathVariable Long offeringId, @RequestBody CreateSessionRequest req) {
        Session s = sessionService.addSession(offeringId, req);
        return ResponseEntity.ok(s);
    }

    @GetMapping("/teachers/{teacherId}/offerings")
    public ResponseEntity<List<Offering>> getOfferings(@PathVariable Long teacherId) {
        return ResponseEntity.ok(offeringService.getOfferingsByTeacher(teacherId));
    }
}
