package service;

import model.Gender;
import model.RiskLevel;
import model.Patient;

public class RiskService {
    private final DiagnosisCatalog catalog;

    public RiskService(DiagnosisCatalog catalog) {
        this.catalog = catalog;
    }

    public RiskLevel classify(Patient patient) {
        RiskLevel level = catalog.baseRiskOf(patient.diagnosisCode());
        if (isSenior(patient)) level = level.raise();
        if (isCardiacRisk(patient)) level = level.raise();
        return level;
    }

    private boolean isSenior(Patient p) {
        return p.age() >= 60;
    }

    private boolean isCardiacRisk(Patient p) {
        boolean cardiac = p.diagnosisCode().startsWith("I");
        int threshold = p.gender() == Gender.M ? 45 : 55;
        return cardiac && p.age() >= threshold;
    }
}
