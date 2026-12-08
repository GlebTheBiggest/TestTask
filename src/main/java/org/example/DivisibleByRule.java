package org.example;

import java.util.Optional;

public class DivisibleByRule implements AlertRule {

    private final int divisor;
    private final String label;

    public DivisibleByRule(int divisor, String label) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Alert label cannot be null or blank");
        }
        this.divisor = divisor;
        this.label = label;
    }

    @Override
    public Optional<String> evaluate(int measurement) {
        return (measurement % divisor == 0)
                ? Optional.of(label)
                : Optional.empty();
    }
}