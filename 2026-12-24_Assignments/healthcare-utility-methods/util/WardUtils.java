package util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class WardUtils {
    private WardUtils() { }

    public static int availableBeds(int total, int occupied) {
        if (total < 0 || occupied < 0 || occupied > total) throw new IllegalArgumentException("invalid bed counts");
        return total - occupied;
    }

    /** Days stayed; a same-day discharge counts as one day. */
    public static long lengthOfStay(LocalDate admitted, LocalDate discharged) {
        if (discharged.isBefore(admitted)) throw new IllegalArgumentException("discharge is before admission");
        return Math.max(1, ChronoUnit.DAYS.between(admitted, discharged));
    }
}