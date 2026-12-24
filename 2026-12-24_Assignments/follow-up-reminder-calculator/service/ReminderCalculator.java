package service;

import java.time.Duration;
import java.time.LocalDateTime;
import model.Appointment;

public class ReminderCalculator {
    private final Duration leadTime;

    public ReminderCalculator(Duration leadTime) { this.leadTime = leadTime; }

    public LocalDateTime reminderTime(Appointment appointment) {
        return appointment.time().minus(leadTime);
    }
}
