package com.undoschool.scheduler.dto;

import com.undoschool.scheduler.model.Session;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class SessionDTO {
    private Long id;
    private Long teacherId;
    private String startTime;
    private String endTime;

    public SessionDTO() {}

    public SessionDTO(Session session, String targetTimezone) {
        this.id = session.getId();
        this.teacherId = session.getTeacherId();
        
        // Target timezone of the parent requesting the view (e.g., Asia/Kolkata)
        ZoneId targetZone = ZoneId.of(targetTimezone);
        
        // Teacher created the time in New York, so the database values are New York local hours
        ZoneId teacherZone = ZoneId.of("America/New_York");

        // Convert correctly from New York time to the Parent's local time instantly
        ZonedDateTime zonedStart = session.getStartTime().atZone(teacherZone).withZoneSameInstant(targetZone);
        ZonedDateTime zonedEnd = session.getEndTime().atZone(teacherZone).withZoneSameInstant(targetZone);

        DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        this.startTime = zonedStart.format(formatter);
        this.endTime = zonedEnd.format(formatter);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
}