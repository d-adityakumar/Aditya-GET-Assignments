package service;

import java.util.Map;
import model.RiskLevel;

public class DiagnosisCatalog {
    private final Map<String, RiskLevel> baseRisk = Map.of(
            "I21", RiskLevel.HIGH, "I10", RiskLevel.MEDIUM, "E11", RiskLevel.MEDIUM,
            "J45", RiskLevel.MEDIUM, "J00", RiskLevel.LOW);

    public RiskLevel baseRiskOf(String code) {
        RiskLevel level = baseRisk.get(code);
        if (level == null) throw new IllegalArgumentException("unknown diagnosis code: " + code);
        return level;
    }
}
