import java.time.LocalTime;
import java.util.Scanner;
import java.util.Set;
import service.PatientRegistry;
import service.SlotSchedule;
import service.EligibilityService;

/** Entry point: a patient is eligible if registered and the time slot is available. */
public class AppointmentEligibilityChecker {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        PatientRegistry registry = new PatientRegistry(Set.of("P001", "P002", "P003", "P004", "P005", "P006"));
        SlotSchedule schedule = new SlotSchedule(Set.of(LocalTime.of(10, 0), LocalTime.of(10, 30)));
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Patient ID (e.g. P001): ");
            String id = in.nextLine();
            System.out.print("Time slot (10:00 or 10:30): ");
            LocalTime slot = LocalTime.parse(in.nextLine().trim());
            System.out.println(new EligibilityService(registry, schedule).check(id, slot).message());
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid time. Use HH:mm");
        }
    }
}
