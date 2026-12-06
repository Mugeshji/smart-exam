
package com.example.OnlineExamination.enums;

public enum AttemptStatus {

    NOT_STARTED("Exam not started"),
    IN_PROGRESS("Exam currently in progress"),
    SUBMITTED("Exam submitted successfully"),
    EVALUATED("Exam evaluated successfully"),
    EXPIRED("Exam time expired");

    private final String description;

    // Constructor
    AttemptStatus(String description) {
        this.description = description;
    }

    // Getter
    public String getDescription() {
        return description;
    }

    // Convert String to AttemptStatus
    public static AttemptStatus fromString(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Attempt status cannot be empty");
        }

        try {
            return AttemptStatus.valueOf(
                    value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid attempt status");
        }
    }

    // Check whether status is valid
    public static boolean isValid(String value) {

        if (value == null) {
            return false;
        }

        try {
            AttemptStatus.valueOf(value.trim().toUpperCase());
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
