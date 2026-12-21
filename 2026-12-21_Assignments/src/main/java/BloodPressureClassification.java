import java.util.Scanner;

public class BloodPressureClassification {

    public static String classifyBP(int systolic, int diastolic) {
        if (systolic <= 0 || diastolic <= 0 || systolic > 300 || diastolic > 200) {
            return "Invalid reading (values out of realistic physiological range)";
        } else if (systolic > 180 || diastolic > 120) {
            return "Hypertensive Crisis (Seek immediate medical attention)";
        } else if (systolic >= 140 || diastolic >= 90) {
            return "High Blood Pressure (Hypertension) Stage 2";
        } else if ((systolic >= 130 && systolic <= 139) || (diastolic >= 80 && diastolic <= 89)) {
            return "High Blood Pressure (Hypertension) Stage 1";
        } else if ((systolic >= 120 && systolic <= 129) && diastolic < 80) {
            return "Elevated";
        } else if (systolic < 90 || diastolic < 60) {
            return "Low Blood Pressure (Hypotension)";
        } else {
            return "Normal";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter Systolic and Diastolic BP (e.g., 120 80) or press Enter to exit: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            // Splits input by spaces or a forward slash (supports "120 80" or "120/80")
            String[] parts = input.split("[\\s/]+");
            if (parts.length != 2) {
                System.out.println("Invalid format. Please enter two numbers (e.g., 120 80 or 120/80).");
                continue;
            }

            try {
                int systolic = Integer.parseInt(parts[0]);
                int diastolic = Integer.parseInt(parts[1]);

                String category = classifyBP(systolic, diastolic);
                System.out.println("Classification: " + category);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter whole numbers only.");
            }
        }

        scanner.close();
    }
}
