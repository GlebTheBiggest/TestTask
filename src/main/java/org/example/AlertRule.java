package org.example;

import java.util.Optional;

@FunctionalInterface
public interface AlertRule {

    /**
     * Evaluates a sensor measurement against this rule.
     *
     * @param measurement the numeric sensor reading
     * @return an Optional containing the alert label if the rule matches, or empty otherwise
     */
    Optional<String> evaluate(int measurement);
}