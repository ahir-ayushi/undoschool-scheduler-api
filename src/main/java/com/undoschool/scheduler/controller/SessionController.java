package com.undoschool.scheduler.controller;

import com.undoschool.scheduler.model.Offering;
import com.undoschool.scheduler.model.Session;
import com.undoschool.scheduler.repository.OfferingRepository;
import com.undoschool.scheduler.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private OfferingRepository offeringRepository;

    @PostMapping
    public ResponseEntity<?> createSession(@RequestBody Map<String, Object> payload) {
        try {
            // Safe extraction of IDs and dates
            Number offeringIdNum = (Number) ((Map<?, ?>) payload.get("offering")).get("id");
            Number teacherIdNum = (Number) payload.get("teacherId");
            
            Long offeringId = offeringIdNum.longValue();
            Long teacherId = teacherIdNum.longValue();
            LocalDateTime startTime = LocalDateTime.parse((String) payload.get("startTime"));
            LocalDateTime endTime = LocalDateTime.parse((String) payload.get("endTime"));

            Offering offering = offeringRepository.findById(offeringId)
                    .orElseThrow(() -> new RuntimeException("Offering not found with ID: " + offeringId));

            Session session = new Session(teacherId, startTime, endTime, offering);
            Session savedSession = sessionRepository.save(session);

            // Return a clean custom JSON to Postman to entirely avoid infinite loops
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", savedSession.getId(),
                "teacherId", savedSession.getTeacherId(),
                "startTime", savedSession.getStartTime().toString(),
                "endTime", savedSession.getEndTime().toString(),
                "offeringId", offering.getId()
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}