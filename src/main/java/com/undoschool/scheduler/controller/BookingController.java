package com.undoschool.scheduler.controller;

import com.undoschool.scheduler.dto.OfferingDTO;
import com.undoschool.scheduler.model.Booking;
import com.undoschool.scheduler.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/offerings/available")
    public ResponseEntity<List<OfferingDTO>> getAvailableOfferings(@RequestParam Long parentId) {
        List<OfferingDTO> offerings = bookingService.getAvailableOfferings(parentId);
        return ResponseEntity.ok(offerings);
    }

    @PostMapping("/bookings")
    public ResponseEntity<?> bookOffering(@RequestBody Map<String, Long> payload) {
        try {
            Long parentId = payload.get("parentId");
            Long offeringId = payload.get("offeringId");

            if (parentId == null || offeringId == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "parentId and offeringId are mandatory fields"));
            }

            Booking booking = bookingService.bookOffering(parentId, offeringId);
            return ResponseEntity.status(HttpStatus.CREATED).body(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<OfferingDTO>> getBookedOfferings(@RequestParam Long parentId) {
        List<OfferingDTO> bookings = bookingService.getBookedOfferings(parentId);
        return ResponseEntity.ok(bookings);
    }
}