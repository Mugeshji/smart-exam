
package com.example.OnlineExamination.enums;

public enum ExamStatus {

    DRAFT("Exam is being prepared"),
    UPCOMING("Exam is scheduled"),
    ACTIVE("Exam is currently available"),
    COMPLETED("Exam has been completed"),
    CANCELLED("Exam has been cancelled");

    private final String description;

    // Constructor
    ExamStatus(String description) {
        this.description = description;
    }

    // Getter
    public String getDescription() {
        return description;
    }

    // Convert String to ExamStatus
    public static ExamStatus fromString(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Exam status cannot be empty");
        }

        try {
            return ExamStatus.valueOf(
                    value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid exam status");
        }
    }

    // Check whether status is valid
    public static boolean isValid(String value) {

        if (value == null) {
            return false;
        }

        try {
            ExamStatus.valueOf(value.trim().toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public String toString() {
        return name();
    }
}
