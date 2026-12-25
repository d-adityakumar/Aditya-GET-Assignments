package util;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

public final class PatientUtils {
    private PatientUtils() { }

    public static int age(LocalDate dob, LocalDate today) {
        if (dob.isAfter(today)) throw new IllegalArgumentException("date of birth is in the future");
        return Period.between(dob, today).getYears();
    }

    public static String formatName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
        return Arrays.stream(name.strip().split("\\s+"))
                .map(w -> w.substring(0, 1).toUpperCase(Locale.ROOT) + w.substring(1).toLowerCase(Locale.ROOT))
                .collect(Collectors.joining(" "));
    }

    public static boolean isValidPatientId(String id) {
        return id != null && id.matches("PAT-\\d{6}");
    }
}