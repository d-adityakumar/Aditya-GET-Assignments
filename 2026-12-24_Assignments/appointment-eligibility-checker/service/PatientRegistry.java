package service;

import java.util.Locale;
import java.util.Set;

public class PatientRegistry {
    private final Set<String> ids;

    public PatientRegistry(Set<String> ids) { this.ids = Set.copyOf(ids); }

    public boolean isRegistered(String id) {
        return id != null && ids.contains(id.trim().toUpperCase(Locale.ROOT));
    }
}
