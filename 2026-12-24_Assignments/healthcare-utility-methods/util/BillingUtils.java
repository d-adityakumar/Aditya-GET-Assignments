package util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class BillingUtils {
    private BillingUtils() { }

    public static BigDecimal finalBill(BigDecimal amount, int discountPercent) {
        if (amount.signum() < 0) throw new IllegalArgumentException("amount cannot be negative");
        if (discountPercent < 0 || discountPercent > 100) throw new IllegalArgumentException("discount must be 0-100");
        return amount.multiply(BigDecimal.valueOf(100 - discountPercent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}