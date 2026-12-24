import java.util.Scanner;
import model.Gender;
import model.Patient;
import service.DiagnosisCatalog;
import service.RiskService;

/** Entry point: classifies risk from age, gender and diagnosis code. Illustrative rules, NOT clinical guidance. */
public class PatientRiskClassifier {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Age: ");
            int age = Integer.parseInt(in.nextLine().trim());
            System.out.print("Gender (M/F/O): ");
            Gender gender = Gender.from(in.nextLine());
            System.out.print("Diagnosis code (I21, I10, E11, J45, J00): ");
            Patient patient = new Patient(age, gender, in.nextLine());
            System.out.println("Risk level: " + new RiskService(new DiagnosisCatalog()).classify(patient));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
