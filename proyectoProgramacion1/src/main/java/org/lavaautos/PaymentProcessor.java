package org.lavaautos;

public class PaymentProcessor {
    // simulación simple: acepta si monto correcto o mayor
    public boolean processPayment(double amountDue, double amountGiven) {
        if (amountGiven >= amountDue) {
            double change = amountGiven - amountDue;
            System.out.printf("Pago aceptado. Cambio: $%.2f%n", change);
            return true;
        } else {
            System.out.println("Pago insuficiente.");
            return false;
        }
    }
}
