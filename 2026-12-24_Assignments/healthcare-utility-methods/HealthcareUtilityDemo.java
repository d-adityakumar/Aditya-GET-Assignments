import java.util.Scanner;
import util.BmiUtils;
import util.PrivacyUtils;

/** Entry point: at registration, show a patient's BMI and a masked mobile number. */
public class HealthcareUtilityDemo {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Weight (kg): ");
            double weight = Double.parseDouble(in.nextLine().trim());
            System.out.print("Height (m): ");
            double height = Double.parseDouble(in.nextLine().trim());
            System.out.print("Mobile (10 digits): ");
            String mobile = in.nextLine().trim();
            double bmi = BmiUtils.calculate(weight, height);
            System.out.printf("BMI: %.1f (%s)%n", bmi, BmiUtils.category(bmi));
            System.out.println("Mobile: " + PrivacyUtils.maskMobile(mobile));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
