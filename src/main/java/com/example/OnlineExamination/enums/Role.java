
package com.example.OnlineExamination.enums;

public enum Role {

    ADMIN("Administrator"),
    STUDENT("Student");

    private final String description;

    // Constructor
    Role(String description) {
        this.description = description;
    }

    // Getter
    public String getDescription() {
        return description;
    }

    // Convert String to Role
    public static Role fromString(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Role cannot be empty");
        }

        try {
            return Role.valueOf(
                    value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid role. Choose ADMIN or STUDENT");
        }
    }

    // Check whether role is valid
    public static boolean isValid(String value) {

        if (value == null) {
            return false;
        }

        try {
            Role.valueOf(value.trim().toUpperCase());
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
