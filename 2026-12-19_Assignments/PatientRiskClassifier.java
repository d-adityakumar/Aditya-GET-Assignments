import java.util.InputMismatchException;
import java.util.Scanner;

public class PatientRiskClassifier {
    // valid score range and band boundaries
    private static final double MIN_SCORE = 0.0;
    private static final double MAX_SCORE = 100.0;
    private static final double MEDIUM_RISK_START = 40.0;
    private static final double HIGH_RISK_START = 70.0;

    public enum RiskLevel {
        LOW("Low Risk"),
        MEDIUM("Medium Risk"),
        HIGH("High Risk");

        private final String label;

        RiskLevel(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    public static void main(String[] args) {
        // --- values and testcases ---
        System.out.println("=== Running Hardcoded Tests ===");
        double[] testScores = {20, 39, 40, 69, 70, 100, -5, 101, Double.NaN};
        for (double score : testScores) {
            printRisk(score);
        }

        // user Input ---
        System.out.println("\n=== Interactive Risk Classification ===");
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter patient risk score (0 - 100): ");
            printRisk(scanner.nextDouble());
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter a numeric value.");
        } finally {
            scanner.close();
        }
    }

    // Classifies the score: 0-39 Low, 40-69 Medium, 70-100 High
    public static RiskLevel classify(double score) {
        if (Double.isNaN(score) || Double.isInfinite(score) || score < MIN_SCORE || score > MAX_SCORE) {
            throw new IllegalArgumentException("Risk score must be a number between 0 and 100.");
        }

        if (score < MEDIUM_RISK_START) {
            return RiskLevel.LOW;
        } else if (score < HIGH_RISK_START) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.HIGH;
    }

    private static void printRisk(double score) {
        try {
            System.out.printf("Risk Score: %.1f -> %s%n", score, classify(score).getLabel());
        } catch (IllegalArgumentException e) {
            System.out.printf("Risk Score: %s -> Error: %s%n", score, e.getMessage());
        }
    }
}