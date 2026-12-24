import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import model.Appointment;
import service.ReminderCalculator;
import service.ReminderScheduler;

/** Entry point: waits and shows a reminder 5 minutes before the appointment. */
public class FollowUpReminderCalculator {
    public static void main(String[] args) throws InterruptedException {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        Scanner in = new Scanner(System.in);
        ReminderCalculator calculator = new ReminderCalculator(Duration.ofMinutes(5));

        while (true) {
            System.out.print("Appointment (yyyy-MM-dd HH:mm): ");
            if (!in.hasNextLine()) return;
            try {
                Appointment appointment = new Appointment(LocalDateTime.parse(in.nextLine().trim(), format));
                LocalDateTime reminder = calculator.reminderTime(appointment);
                if (!reminder.isAfter(LocalDateTime.now())) {
                    System.out.println("Error: the reminder time has passed. Please enter another time.");
                    continue;
                }
                System.out.println("Waiting. Reminder at " + reminder.format(format) + " (Ctrl+C to cancel)");
                new ReminderScheduler().waitUntil(reminder);
                System.out.println("\u0007REMINDER: your appointment is at " + appointment.time().format(format));
                return;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid input. Example: 2026-12-26 10:30");
            }
        }
    }
}