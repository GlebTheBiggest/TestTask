package org.example;

public class Main {
    static void main() {
        for (int i = 1; i <= 20; i++) {
            System.out.println(evaluateMeasurement(i));
        }
    }

    private static String evaluateMeasurement(int value) {
        if (value % 3 == 0 && value % 5 == 0) {
            return "LOWADVISORY";
        }
        if (value % 3 == 0) {
            return "LOW";
        }
        if (value % 5 == 0) {
            return "ADVISORY";
        }
        return String.valueOf(value);
    }
}