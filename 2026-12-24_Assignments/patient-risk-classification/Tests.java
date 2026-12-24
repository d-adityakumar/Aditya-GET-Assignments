import model.Gender;
import model.RiskLevel;
import model.Patient;
import service.DiagnosisCatalog;
import service.RiskService;

class Tests {
    static void run() {
        RiskService service = new RiskService(new DiagnosisCatalog());
        check("young cold is LOW", service.classify(new Patient(20, Gender.F, "J00")) == RiskLevel.LOW);
        check("senior cold is MEDIUM", service.classify(new Patient(60, Gender.F, "J00")) == RiskLevel.MEDIUM);
        check("male 45 with I10 is HIGH", service.classify(new Patient(45, Gender.M, "i10")) == RiskLevel.HIGH);
        check("female 45 with I10 is MEDIUM", service.classify(new Patient(45, Gender.F, "I10")) == RiskLevel.MEDIUM);
        boolean rejected = false;
        try { service.classify(new Patient(30, Gender.O, "XYZ")); } catch (IllegalArgumentException e) { rejected = true; }
        check("unknown code rejected", rejected);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
