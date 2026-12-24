package model;

public enum Eligibility {
    ELIGIBLE("Eligible"),
    NOT_REGISTERED("Not eligible: patient is not registered"),
    SLOT_UNAVAILABLE("Not eligible: time slot is not available");

    private final String message;

    Eligibility(String message) { this.message = message; }

    public String message() { return message; }
}
