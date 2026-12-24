package util;

public final class PrivacyUtils {
    private PrivacyUtils() { }

    public static String maskMobile(String mobile) {
        if (mobile == null || !mobile.matches("\\d{10}")) throw new IllegalArgumentException("mobile must be 10 digits");
        return "******" + mobile.substring(6);
    }
}
