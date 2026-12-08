package org.example;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class AlertEngine {

    private final List<AlertRule> rules;

    public AlertEngine(List<AlertRule> rules) {
        Objects.requireNonNull(rules, "Rules list cannot be null");
        this.rules = List.copyOf(rules);
    }

    public String evaluate(int measurement) {
        String combinedAlerts = rules.stream()
                .map(rule -> rule.evaluate(measurement))
                .flatMap(Optional::stream)
                .collect(Collectors.joining());

        return combinedAlerts.isEmpty()
                ? String.valueOf(measurement)
                : combinedAlerts;
    }
}