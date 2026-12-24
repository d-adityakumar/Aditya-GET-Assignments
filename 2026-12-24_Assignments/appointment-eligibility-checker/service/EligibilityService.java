package service;

import java.time.LocalTime;
import model.Eligibility;

public class EligibilityService {
    private final PatientRegistry registry;
    private final SlotSchedule schedule;

    public EligibilityService(PatientRegistry registry, SlotSchedule schedule) {
        this.registry = registry;
        this.schedule = schedule;
    }

    public Eligibility check(String patientId, LocalTime slot) {
        if (!registry.isRegistered(patientId)) return Eligibility.NOT_REGISTERED;
        if (!schedule.isAvailable(slot)) return Eligibility.SLOT_UNAVAILABLE;
        return Eligibility.ELIGIBLE;
    }
}
