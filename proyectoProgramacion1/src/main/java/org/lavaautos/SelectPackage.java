package org.lavaautos;

import org.lavaautos.ServiceDatabase.PackageInfo;

public class SelectPackage extends Transaction {
    private final CarWash carWash;
    private final Screen screen;
    private final Keypad keypad;
    private final ServiceDatabase database;

    public SelectPackage(CarWash carWash, Screen screen, Keypad keypad, ServiceDatabase database) {
        this.carWash = carWash;
        this.screen = screen;
        this.keypad = keypad;
        this.database = database;
    }

    @Override
    public void execute() {
        screen.displayLine("Paquetes disponibles:");
        for (PackageInfo p : database.getAllPackages().values()) {
            screen.showPackage(p.id, p.name, p.price, p.durationMin);
        }
        screen.display("Ingrese id del paquete a seleccionar: ");
        int id = keypad.getInt();
        if (database.getPackage(id) != null) {
            carWash.selectedPackageId = id;
            carWash.paid = false; // requiere nuevo pago
            screen.displayLine("Paquete seleccionado: " + database.getPackage(id).name);
        } else {
            screen.displayLine("Paquete no encontrado.");
        }
    }
}
