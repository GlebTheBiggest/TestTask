package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        int input;
        Scanner scanner = new Scanner(System.in);
        input = scanner.nextInt();
        boolean printed = false;
        for (int i = 1; i < input; i++) {
            if (i % 3 == 0) {
                System.out.print("LOW");
                printed = true;
            }
            if (i % 5 == 0) {
                System.out.print("ADVISORY");
                printed = true;
            }
            if (!printed) {
                System.out.println(i);
            } else {
                System.out.println();
            }
            printed = false;
        }
    }
}
