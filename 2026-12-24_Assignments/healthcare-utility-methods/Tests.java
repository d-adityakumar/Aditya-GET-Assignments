import util.BmiUtils;
import util.PrivacyUtils;

class Tests {
    static void run() {
        check("bmi", Math.abs(BmiUtils.calculate(70, 1.75) - 22.857) < 0.001);
        check("category boundaries", BmiUtils.category(18.5).equals("Normal") && BmiUtils.category(30).equals("Obese"));
        check("mask", PrivacyUtils.maskMobile("9876543210").equals("******3210"));
        boolean rejected = false;
        try { PrivacyUtils.maskMobile("123"); } catch (IllegalArgumentException e) { rejected = true; }
        check("short mobile rejected", rejected);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
