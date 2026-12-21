import java.util.Scanner;

public class BMICalculator {

    public static double calculateBMI(double weightKg, double heightCm) {
        double heightMeters = heightCm / 100.0;
        return weightKg / (heightMeters * heightMeters);
    }

    // Classification using Indian Consensus Guidelines (Misra et al. / MoHFW)
    public static String classifyIndianBMI(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 23.0) {
            return "Normal weight";
        } else if (bmi < 25.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    // Classification using Global WHO Guidelines
    public static String classifyGlobalBMI(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Normal weight";
        } else if (bmi < 30.0) {
            return "Overweight";
        } else if (bmi < 35.0) {
            return "Obesity Class 1";
        } else if (bmi < 40.0) {
            return "Obesity Class 2";
        } else {
            return "Obesity Class 3 (Severe Obesity)";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter Weight (kg) and Height (cm) (e.g., 70 175) or press Enter to exit: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            String[] parts = input.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Invalid format. Please enter two numbers separated by space (e.g., 70 175).");
                continue;
            }

            try {
                double weightKg = Double.parseDouble(parts[0]);
                double heightCm = Double.parseDouble(parts[1]);

                if (weightKg <= 10 || weightKg > 500 || heightCm <= 50 || heightCm > 300) {
                    System.out.println("Invalid values. Enter realistic weight (10–500 kg) and height (50–300 cm).");
                    continue;
                }

                double bmi = calculateBMI(weightKg, heightCm);
                System.out.printf("BMI: %.2f kg/m²%n", bmi);
                System.out.println("Indian Cutoff Category : " + classifyIndianBMI(bmi));
                System.out.println("Global WHO Category    : " + classifyGlobalBMI(bmi));

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values only.");
            }
        }

        scanner.close();
    }
}
