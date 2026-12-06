
package com.example.OnlineExamination.enums;

public enum AnswerOption {

    A("Option A"),
    B("Option B"),
    C("Option C"),
    D("Option D");

    private final String description;

    // Constructor
    AnswerOption(String description) {
        this.description = description;
    }

    // Getter
    public String getDescription() {
        return description;
    }

    // Convert String to AnswerOption
    public static AnswerOption fromString(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Answer option cannot be empty");
        }

        try {
            return AnswerOption.valueOf(
                    value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid answer option. Choose A, B, C or D");
        }
    }

    // Check whether an option is valid
    public static boolean isValid(String value) {

        if (value == null) {
            return false;
        }

        try {
            AnswerOption.valueOf(value.trim().toUpperCase());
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
