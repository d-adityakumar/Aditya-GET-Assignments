import java.util.InputMismatchException;
import java.util.Scanner;

public class BMICalculator {
    // conversions
    private static final double FEET_TO_METERS = 0.3048;
    private static final double INCHES_TO_METERS = 0.0254;

    public static void main(String[] args) {
        // --- values and testcases ---
        System.out.println("=== Running Hardcoded Tests ===");
        calculateFromFeetAndInches(72.5, 5, 9);    // Valid: 5 ft 9 in (~1.75 m)
        calculateFromFeetAndInches(70.0, 0, 0);    // Zero height
        calculateFromFeetAndInches(70.0, 5, 14);   // Edge case: Inches >= 12
        calculateFromFeetAndInches(-65.0, 5, 7);   // Negative weight
        calculateFromFeetAndInches(70.0, 12, 0);   // Unrealistic height (12 ft)

        // user Input ---
        System.out.println("\n=== Interactive BMI Calculator ===");
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter weight in kilograms (kg): ");
            double userWeight = scanner.nextDouble();
            System.out.print("Enter height (feet part, e.g., 5): ");
            double feet = scanner.nextDouble();
            System.out.print("Enter remaining height (inches part, e.g., 9 or 0): ");
            double inches = scanner.nextDouble();
            calculateFromFeetAndInches(userWeight, feet, inches);
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter numeric values only.");
        } finally {
            scanner.close();
        }
    }

    // Helper method to validate feet/inches and convert to meters
    public static void calculateFromFeetAndInches(double weightKg, double feet, double inches) {
        if (Double.isNaN(feet) || Double.isInfinite(feet) ||
                Double.isNaN(inches) || Double.isInfinite(inches)) {
            System.out.println("Error: Feet and inches must be valid finite numbers.");
            return;
        }

        // Prevent negative values or inches >= 12 (e.g., 5 ft 14 in should be entered as 6 ft 2 in)
        if (feet < 0 || inches < 0 || inches >= 12) {
            System.out.println("Error: Feet must be >= 0 and inches must be between 0 and 11.99.");
            return;
        }

        double heightMeters = (feet * FEET_TO_METERS) + (inches * INCHES_TO_METERS);
        calculateAndPrintBMI(weightKg, heightMeters);
    }

    public static void calculateAndPrintBMI(double weightKg, double heightMeters) {
        if (Double.isNaN(weightKg) || Double.isInfinite(weightKg) ||
                Double.isNaN(heightMeters) || Double.isInfinite(heightMeters)) {
            System.out.println("Error: Weight and height must be valid finite numbers.");
            return;
        }

        if (weightKg <= 0 || heightMeters <= 0) {
            System.out.println("Error: Weight and height must be greater than zero.");
            return;
        }

        // 3.0 meters is ~9.84 feet
        if (heightMeters > 3.0 || weightKg > 700.0) {
            System.out.println("Warning: Values exceed realistic human bounds.");
            return;
        }

        double bmi = weightKg / (heightMeters * heightMeters);

        String category;
        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25.0) {
            category = "Normal weight";
        } else if (bmi < 30.0) {
            category = "Overweight";
        } else {
            category = "Obesity";
        }

        System.out.printf("Weight: %.1f kg | Height: %.2f m -> BMI: %.2f (%s)%n",
                weightKg, heightMeters, bmi, category);
    }
}
