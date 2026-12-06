
package com.example.OnlineExamination.dto;

import java.time.LocalDateTime;

public class ResultResponse {

    private Integer attemptId;

    private Integer examId;

    private String examTitle;

    private String studentName;

    private Integer totalMarks;

    private Integer obtainedMarks;

    private Double percentage;

    private String status;

    private LocalDateTime startedAt;

    private LocalDateTime submittedAt;

    // Default Constructor
    public ResultResponse() {
    }

    // Parameterized Constructor
    public ResultResponse(Integer attemptId, Integer examId,
            String examTitle, String studentName,
            Integer totalMarks, Integer obtainedMarks,
            Double percentage, String status,
            LocalDateTime startedAt, LocalDateTime submittedAt) {

        this.attemptId = attemptId;
        this.examId = examId;
        this.examTitle = examTitle;
        this.studentName = studentName;
        this.totalMarks = totalMarks;
        this.obtainedMarks = obtainedMarks;
        this.percentage = percentage;
        this.status = status;
        this.startedAt = startedAt;
        this.submittedAt = submittedAt;
    }

    // Getters and Setters

    public Integer getAttemptId() {
        return attemptId;
    }

    public void setAttemptId(Integer attemptId) {
        this.attemptId = attemptId;
    }

    public Integer getExamId() {
        return examId;
    }

    public void setExamId(Integer examId) {
        this.examId = examId;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public void setExamTitle(String examTitle) {
        this.examTitle = examTitle;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }

    public Integer getObtainedMarks() {
        return obtainedMarks;
    }

    public void setObtainedMarks(Integer obtainedMarks) {
        this.obtainedMarks = obtainedMarks;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    @Override
    public String toString() {
        return "ResultResponse [attemptId=" + attemptId
                + ", examId=" + examId
                + ", examTitle=" + examTitle
                + ", studentName=" + studentName
                + ", totalMarks=" + totalMarks
                + ", obtainedMarks=" + obtainedMarks
                + ", percentage=" + percentage
                + ", status=" + status
                + ", startedAt=" + startedAt
                + ", submittedAt=" + submittedAt + "]";
    }
}
