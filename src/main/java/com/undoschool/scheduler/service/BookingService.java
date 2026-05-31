package com.undoschool.scheduler.service;

import com.undoschool.scheduler.dto.OfferingDTO;
import com.undoschool.scheduler.model.Booking;
import com.undoschool.scheduler.model.Offering;
import com.undoschool.scheduler.model.Session;
import com.undoschool.scheduler.model.User;
import com.undoschool.scheduler.repository.BookingRepository;
import com.undoschool.scheduler.repository.OfferingRepository;
import com.undoschool.scheduler.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private OfferingRepository offeringRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Booking bookOffering(Long parentId, Long offeringId) {
        User parent = userRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        if (!"PARENT".equalsIgnoreCase(parent.getRole())) {
            throw new RuntimeException("Only users with PARENT role can book offerings");
        }

        Offering targetOffering = offeringRepository.findById(offeringId)
                .orElseThrow(() -> new RuntimeException("Offering not found"));

        if (bookingRepository.existsByParentIdAndOfferingId(parentId, offeringId)) {
            throw new RuntimeException("You have already booked this offering");
        }

        List<Booking> existingBookings = bookingRepository.findByParentId(parentId);
        List<Session> newSessions = targetOffering.getSessions();

        for (Booking existingBooking : existingBookings) {
            for (Session existingSession : existingBooking.getOffering().getSessions()) {
                for (Session newSession : newSessions) {
                    if (newSession.getStartTime().isBefore(existingSession.getEndTime()) &&
                        newSession.getEndTime().isAfter(existingSession.getStartTime())) {
                        throw new RuntimeException("Booking failed: Time conflict detected with your existing schedules!");
                    }
                }
            }
        }

        Booking booking = new Booking(parent, targetOffering);
        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public List<OfferingDTO> getAvailableOfferings(Long parentId) {
        User parent = userRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found"));
        
        String targetTimezone = parent.getTimezone();

        return offeringRepository.findAll().stream()
                .map(offering -> new OfferingDTO(offering, targetTimezone))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OfferingDTO> getBookedOfferings(Long parentId) {
        User parent = userRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        String targetTimezone = parent.getTimezone();

        return bookingRepository.findByParentId(parentId).stream()
                .map(Booking::getOffering)
                .map(offering -> new OfferingDTO(offering, targetTimezone))
                .collect(Collectors.toList());
    }
}