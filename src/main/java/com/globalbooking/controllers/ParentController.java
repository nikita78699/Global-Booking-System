package com.globalbooking.controllers;

import com.globalbooking.dtos.BookingRequest;
import com.globalbooking.entities.Booking;
import com.globalbooking.entities.Offering;
import com.globalbooking.repositories.OfferingRepository;
import com.globalbooking.services.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ParentController {
    private final OfferingRepository offeringRepository;
    private final BookingService bookingService;

    public ParentController(OfferingRepository offeringRepository, BookingService bookingService) {
        this.offeringRepository = offeringRepository;
        this.bookingService = bookingService;
    }

    @GetMapping("/offerings")
    public ResponseEntity<List<Offering>> listOfferings() {
        return ResponseEntity.ok(offeringRepository.findAll());
    }

    @PostMapping("/parents/{parentId}/bookings")
    public ResponseEntity<Booking> bookOffering(@PathVariable Long parentId, @RequestBody BookingRequest req) {
        Booking b = bookingService.bookOffering(parentId, req);
        return ResponseEntity.ok(b);
    }

    @GetMapping("/parents/{parentId}/bookings")
    public ResponseEntity<List<Booking>> getBookings(@PathVariable Long parentId) {
        return ResponseEntity.ok(bookingService.getBookingsForParent(parentId));
    }
}
