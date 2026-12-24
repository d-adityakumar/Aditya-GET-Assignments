package model;

import java.util.Locale;

public enum Gender {
    M, F, O;

    public static Gender from(String text) {
        try {
            return valueOf(text.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("gender must be M, F or O");
        }
    }
}
