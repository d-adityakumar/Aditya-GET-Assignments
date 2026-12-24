import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import model.Appointment;
import service.ReminderCalculator;

/** Entry point: the reminder is 5 minutes before the appointment. */
public class FollowUpReminderCalculator {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.print("Appointment (yyyy-MM-dd HH:mm): ");
        try {
            Appointment a = new Appointment(LocalDateTime.parse(new Scanner(System.in).nextLine().trim(), format));
            LocalDateTime reminder = new ReminderCalculator(Duration.ofMinutes(5)).reminderTime(a);
            System.out.println("Reminder at: " + reminder.format(format));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid input. Example: 2026-12-26 10:30");
        }
    }
}
