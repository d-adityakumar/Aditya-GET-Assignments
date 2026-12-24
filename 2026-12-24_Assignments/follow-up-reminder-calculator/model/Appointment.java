package model;

import java.time.LocalDateTime;

public record Appointment(LocalDateTime time) {
    public Appointment {
        if (time == null) throw new IllegalArgumentException("time is required");
    }
}
