package util;

public final class BmiUtils {
    private BmiUtils() { }

    public static double calculate(double weightKg, double heightM) {
        if (!(weightKg > 0 && weightKg <= 500) || !(heightM >= 0.3 && heightM <= 2.8)) {
            throw new IllegalArgumentException("weight or height out of range");
        }
        return weightKg / (heightM * heightM);
    }

    public static String category(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }
}
