import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import util.BillingUtils;
import util.BmiUtils;
import util.PatientUtils;
import util.PrivacyUtils;
import util.WardUtils;

/** Entry point: a menu of day-to-day hospital helpers. */
public class HealthcareUtilityDemo {
    private static final Scanner IN = new Scanner(System.in);

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        while (true) {
            System.out.println("""

                    1. BMI              2. Mask mobile     3. Patient age
                    4. Format name      5. Check ID        6. Final bill
                    7. Available beds   8. Length of stay  0. Exit""");
            try {
                String choice = ask("Choice");
                if (choice.equals("0")) return;
                run(choice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use yyyy-MM-dd");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (NoSuchElementException e) {
                return; // input closed
            }
        }
    }

    private static void run(String choice) {
        switch (choice) {
            case "1" -> {
                double bmi = BmiUtils.calculate(Double.parseDouble(ask("Weight (kg)")), Double.parseDouble(ask("Height (m)")));
                System.out.printf("BMI: %.1f (%s)%n", bmi, BmiUtils.category(bmi));
            }
            case "2" -> System.out.println(PrivacyUtils.maskMobile(ask("Mobile (10 digits)")));
            case "3" -> System.out.println("Age: " + PatientUtils.age(askDate("Date of birth"), LocalDate.now()));
            case "4" -> System.out.println(PatientUtils.formatName(ask("Name")));
            case "5" -> System.out.println(PatientUtils.isValidPatientId(ask("Patient ID (PAT-000000)")) ? "Valid" : "Not valid");
            case "6" -> System.out.println("Payable: " + BillingUtils.finalBill(
                    new BigDecimal(ask("Amount")), Integer.parseInt(ask("Discount %"))));
            case "7" -> System.out.println("Available: " + WardUtils.availableBeds(
                    Integer.parseInt(ask("Total beds")), Integer.parseInt(ask("Occupied beds"))));
            case "8" -> System.out.println("Days: " + WardUtils.lengthOfStay(askDate("Admitted"), askDate("Discharged")));
            default -> System.out.println("Unknown choice");
        }
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return IN.nextLine().trim();
    }

    private static LocalDate askDate(String label) {
        return LocalDate.parse(ask(label + " (yyyy-MM-dd)"));
    }
}