package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        int input;
        Scanner scanner = new Scanner(System.in);
        input = scanner.nextInt();
        DivisibilityRule rule1 = new DivisibilityRule(3, "LOW");
        DivisibilityRule rule2 = new DivisibilityRule(5, "ADVISORY");
        AlertEngine engine = new AlertEngine();
        engine.addToRuleList(rule1);
        engine.addToRuleList(rule2);
        engine.check(input);
    }
}
