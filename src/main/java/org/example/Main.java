package org.example;

import java.util.List;

public class Main {
    static void main() {
        List<AlertRule> rules = List.of(
                new DivisibleByRule(3, "LOW"),
                new DivisibleByRule(5, "ADVISORY")
        );

        AlertEngine engine = new AlertEngine(rules);

        for (int i = 1; i <= 20; i++) {
            System.out.println(engine.evaluate(i));
        }
    }
}