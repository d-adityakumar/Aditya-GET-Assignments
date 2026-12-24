package service;

import model.OpdToken;

public class OpdDesk {
    private final TokenSequence sequence;

    public OpdDesk(TokenSequence sequence) { this.sequence = sequence; }

    public OpdToken register(String patientName) {
        if (patientName == null || patientName.isBlank()) throw new IllegalArgumentException("name is required");
        return new OpdToken(sequence.next(), patientName.strip());
    }
}
