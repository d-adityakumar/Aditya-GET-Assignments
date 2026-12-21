import java.util.Scanner;

public class MedicineDosageCalculator {

    public static double calculateRequiredMg(double weightKg, double dosePerKg, double maxSingleDoseMg) {
        double calculatedDose = weightKg * dosePerKg;
        if (maxSingleDoseMg > 0 && calculatedDose > maxSingleDoseMg) {
            return maxSingleDoseMg;
        }
        return calculatedDose;
    }

    public static double calculateVolumeMl(double requiredMg, double stockStrengthMg, double stockVolumeMl) {
        return (requiredMg / stockStrengthMg) * stockVolumeMl;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Weight-Based Dosage Calculator (Press Enter at any prompt to exit) ---");

            try {
                System.out.print("Patient Weight (kg) [e.g., 20]: ");
                String weightInput = scanner.nextLine().trim();
                if (weightInput.isEmpty()) break;
                double weightKg = Double.parseDouble(weightInput);

                System.out.print("Prescribed Dose Parameter (mg/kg) [e.g., 15]: ");
                String doseInput = scanner.nextLine().trim();
                if (doseInput.isEmpty()) break;
                double dosePerKg = Double.parseDouble(doseInput);

                System.out.print("Max Single Dose Cap (mg) [enter 0 if none, e.g., 1000]: ");
                String maxInput = scanner.nextLine().trim();
                if (maxInput.isEmpty()) break;
                double maxSingleDoseMg = Double.parseDouble(maxInput);

                System.out.print("Medication Concentration (mg per mL, e.g., 250 5 for 250mg/5mL): ");
                String concInput = scanner.nextLine().trim();
                if (concInput.isEmpty()) break;
                String[] concParts = concInput.split("[\\s/]+");
                if (concParts.length != 2) {
                    System.out.println("Invalid concentration format. Enter two numbers like '250 5' or '250/5'.");
                    continue;
                }
                double stockStrengthMg = Double.parseDouble(concParts[0]);
                double stockVolumeMl = Double.parseDouble(concParts[1]);

                if (weightKg <= 0.5 || weightKg > 300 || dosePerKg <= 0 || maxSingleDoseMg < 0
                        || stockStrengthMg <= 0 || stockVolumeMl <= 0) {
                    System.out.println("Invalid values. Weight must be 0.5–300 kg and dosage/concentration > 0.");
                    continue;
                }

                double rawDoseMg = weightKg * dosePerKg;
                double finalDoseMg = calculateRequiredMg(weightKg, dosePerKg, maxSingleDoseMg);
                double volumeMl = calculateVolumeMl(finalDoseMg, stockStrengthMg, stockVolumeMl);

                System.out.println("\n--- Calculation Result ---");
                if (maxSingleDoseMg > 0 && rawDoseMg > maxSingleDoseMg) {
                    System.out.printf("Note: Weight-based calculation (%.2f mg) capped at max single dose.%n", rawDoseMg);
                }
                System.out.printf("Calculated Dose   : %.2f mg%n", finalDoseMg);
                System.out.printf("Volume to Give  : %.2f mL (of %.0f mg / %.0f mL solution)%n",
                        volumeMl, stockStrengthMg, stockVolumeMl);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values only.");
            }
        }

        System.out.println("Exiting...");
        scanner.close();
    }
}
