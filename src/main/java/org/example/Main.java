package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        int input;
        Scanner scanner = new Scanner(System.in);
        input = scanner.nextInt();
        for (int i = 1; i < input; i++) {
            if (i % 3 == 0) {
                System.out.println("LOW");
            } else if (i % 5 == 0) {
                System.out.println("ADVISORY");
            }
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("LOWADVISORY");
            }
            System.out.println(i);
        }
    }
}
