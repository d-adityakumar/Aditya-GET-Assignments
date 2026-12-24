import java.time.Duration;
import java.time.LocalDateTime;
import model.Appointment;
import service.ReminderCalculator;

class Tests {
    static void run() {
        ReminderCalculator c = new ReminderCalculator(Duration.ofMinutes(5));
        check("5 minutes before", c.reminderTime(at("2026-12-26T10:30")).equals(LocalDateTime.parse("2026-12-26T10:25")));
        check("crosses midnight and year", c.reminderTime(at("2027-01-01T00:02")).equals(LocalDateTime.parse("2026-12-31T23:57")));
    }

    private static Appointment at(String text) {
        return new Appointment(LocalDateTime.parse(text));
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
