package org.lavaautos;
// java

import org.lavaautos.ServiceDatabase.PackageInfo;

public class Payment extends Transaction {
    private final CarWash carWash;
    private final Screen screen;
    private final Keypad keypad;
    private final PaymentProcessor processor;
    private final ServiceDatabase database;

    public Payment(CarWash carWash, Screen screen, Keypad keypad, PaymentProcessor processor, ServiceDatabase database) {
        this.carWash = carWash;
        this.screen = screen;
        this.keypad = keypad;
        this.processor = processor;
        this.database = database;
    }

    @Override
    public void execute() {
        if (carWash.selectedPackageId < 0) {
            screen.displayLine("No hay paquete seleccionado. Seleccione un paquete primero.");
            return;
        }
        PackageInfo p = database.getPackage(carWash.selectedPackageId);
        screen.displayLine("Total a pagar: $" + String.format("%.2f", p.price));
        screen.display("Ingrese monto a pagar: ");
        double given = keypad.getDouble();
        boolean ok = processor.processPayment(p.price, given);
        carWash.paid = ok;
        if (ok) {
            screen.displayLine("Pago registrado.");
        } else {
            screen.displayLine("Pago fallido. Intente nuevamente.");
        }
    }
}
