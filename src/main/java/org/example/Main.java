package org.example;

import java.util.List;

public class Main {
    static void main() {
        List<AlertRule> rules = List.of(
                new DivisibleByRule(3, "LOW"),
                new DivisibleByRule(5, "ADVISORY"),
                new DivisibleByRule(7, "WARN")
        );

        AlertEngine engine = new AlertEngine(rules);

        for (int i = 1; i <= 21; i++) {
            System.out.println(engine.evaluate(i));
        }
    }
}