package model;

public record Week(int holidays) {
    public static final int DAYS = 7;

    public Week {
        if (holidays < 0 || holidays > DAYS) throw new IllegalArgumentException("holidays must be 0-7");
    }
}
