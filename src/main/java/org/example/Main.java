package org.example;

public class Main {
    static void main() {
        for (int i = 1; i <= 20; i++) {
            System.out.println(evaluateMeasurement(i));
        }
    }

    private static String evaluateMeasurement(int value) {
        StringBuilder alert = new StringBuilder();

        if (value % 3 == 0) {
            alert.append("LOW");
        }
        if (value % 5 == 0) {
            alert.append("ADVISORY");
        }

        return alert.isEmpty() ? String.valueOf(value) : alert.toString();
    }
}