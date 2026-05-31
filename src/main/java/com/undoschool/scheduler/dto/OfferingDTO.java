package com.undoschool.scheduler.dto;

import com.undoschool.scheduler.model.Offering;
import java.util.List;
import java.util.stream.Collectors;

public class OfferingDTO {
    private Long id;
    private String title;
    private String semester;
    private String courseName;
    private List<SessionDTO> sessions;

    public OfferingDTO() {}

    public OfferingDTO(Offering offering, String targetTimezone) {
        this.id = offering.getId();
        this.title = offering.getTitle();
        this.semester = offering.getSemester();
        this.courseName = offering.getCourse().getTitle();
        this.sessions = offering.getSessions().stream()
                .map(session -> new SessionDTO(session, targetTimezone))
                .collect(Collectors.toList());
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public List<SessionDTO> getSessions() { return sessions; }
    public void setSessions(List<SessionDTO> sessions) { this.sessions = sessions; }
}