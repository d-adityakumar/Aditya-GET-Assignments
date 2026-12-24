import java.time.LocalTime;
import java.util.Set;
import model.Eligibility;
import service.PatientRegistry;
import service.SlotSchedule;
import service.EligibilityService;

class Tests {
    static void run() {
        EligibilityService s = new EligibilityService(
                new PatientRegistry(Set.of("P001")), new SlotSchedule(Set.of(LocalTime.of(10, 0))));
        check("eligible", s.check("p001", LocalTime.of(10, 0)) == Eligibility.ELIGIBLE);
        check("not registered", s.check("P999", LocalTime.of(10, 0)) == Eligibility.NOT_REGISTERED);
        check("slot unavailable", s.check("P001", LocalTime.of(11, 0)) == Eligibility.SLOT_UNAVAILABLE);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
