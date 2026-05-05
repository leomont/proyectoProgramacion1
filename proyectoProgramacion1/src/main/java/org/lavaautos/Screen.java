package org.lavaautos;

public class Screen {
    public void display(String message) {
        System.out.print(message);
    }
    public void displayLine(String message) {
        System.out.println(message);
    }
    public void showPackage(int id, String name, double price, int durationMin) {
        System.out.printf("Paquete %d: %s - $%.2f - %d min%n", id, name, price, durationMin);
    }
}
