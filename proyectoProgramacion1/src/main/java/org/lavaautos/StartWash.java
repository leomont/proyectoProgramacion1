package org.lavaautos;

import org.lavaautos.ServiceDatabase.PackageInfo;

public class StartWash extends Transaction {
    private final CarWash carWash;
    private final Screen screen;
    private final ServiceDatabase database;

    public StartWash(CarWash carWash, Screen screen, ServiceDatabase database) {
        this.carWash = carWash;
        this.screen = screen;
        this.database = database;
    }

    @Override
    public void execute() {
        if (carWash.selectedPackageId < 0) {
            screen.displayLine("No hay paquete seleccionado.");
            return;
        }
        if (!carWash.paid) {
            screen.displayLine("Debe pagar antes de iniciar el lavado.");
            return;
        }
        PackageInfo p = database.getPackage(carWash.selectedPackageId);
        screen.displayLine("Iniciando lavado: " + p.name);
        // simulación simple de duración
        screen.displayLine("Lavando... (aprox " + p.durationMin + " min)");
        // reset estado
        carWash.selectedPackageId = -1;
        carWash.paid = false;
        screen.displayLine("Lavado completado. ¡Gracias!");
    }
}

