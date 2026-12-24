package model;

import java.util.Locale;

public record Patient(int age, Gender gender, String diagnosisCode) {
    public Patient {
        if (age < 0 || age > 130) throw new IllegalArgumentException("age must be 0-130");
        if (gender == null || diagnosisCode == null) throw new IllegalArgumentException("gender and code are required");
        diagnosisCode = diagnosisCode.trim().toUpperCase(Locale.ROOT);
    }
}
