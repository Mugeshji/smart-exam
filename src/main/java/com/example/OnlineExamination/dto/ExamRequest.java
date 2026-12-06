
package com.example.OnlineExamination.dto;

import java.time.LocalDateTime;

public class ExamRequest {

    private String examTitle;

    private String subject;

    private Integer duration;

    private Integer totalMarks;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String status;

    // Default Constructor
    public ExamRequest() {
    }

    // Parameterized Constructor
    public ExamRequest(String examTitle, String subject,
            Integer duration, Integer totalMarks,
            LocalDateTime startTime, LocalDateTime endTime,
            String status) {

        this.examTitle = examTitle;
        this.subject = subject;
        this.duration = duration;
        this.totalMarks = totalMarks;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    // Getters and Setters

    public String getExamTitle() {
        return examTitle;
    }

    public void setExamTitle(String examTitle) {
        this.examTitle = examTitle;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ExamRequest [examTitle=" + examTitle
                + ", subject=" + subject
                + ", duration=" + duration
                + ", totalMarks=" + totalMarks
                + ", startTime=" + startTime
                + ", endTime=" + endTime
                + ", status=" + status + "]";
    }
}
