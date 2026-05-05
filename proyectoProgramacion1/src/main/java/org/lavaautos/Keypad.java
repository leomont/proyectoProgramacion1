package org.lavaautos;

import java.util.Scanner;

public class Keypad {
    private final Scanner scanner = new Scanner(System.in);

    public int getInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Entrada inválida. Intente de nuevo: ");
        }
        return scanner.nextInt();
    }

    public double getDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Entrada inválida. Intente de nuevo: ");
        }
        return scanner.nextDouble();
    }

    public void close() {
        scanner.close();
    }
}
