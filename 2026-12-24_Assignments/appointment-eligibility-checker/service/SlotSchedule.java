package service;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class SlotSchedule {
    private final Set<LocalTime> openSlots;

    public SlotSchedule(Set<LocalTime> slots) { this.openSlots = new HashSet<>(slots); }

    public boolean isAvailable(LocalTime slot) {
        return slot != null && openSlots.contains(slot);
    }
}
