package model;

public enum RiskLevel {
    LOW, MEDIUM, HIGH;

    public RiskLevel raise() {
        return this == LOW ? MEDIUM : HIGH;
    }
}
