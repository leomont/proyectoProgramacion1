package org.lavaautos;

// java

public class CarWash {
    private final Screen screen;
    private final Keypad keypad;
    private final ServiceDatabase database;
    private final PaymentProcessor paymentProcessor;

    // estado simple
    int selectedPackageId = -1;
    boolean paid = false;

    public CarWash() {
        screen = new Screen();
        keypad = new Keypad();
        database = new ServiceDatabase();
        paymentProcessor = new PaymentProcessor();
    }

    public void run() {
        boolean userExited = false;
        screen.displayLine("Bienvenido al Lava Autos");
        while (!userExited) {
            screen.displayLine("\nMenú:\n1 - Seleccionar paquete\n2 - Pagar\n3 - Iniciar lavado\n4 - Salir");
            screen.display("Seleccione una opción: ");
            int option = keypad.getInt();

            switch (option) {
                case 1:
                    new SelectPackage(this, screen, keypad, database).execute();
                    break;
                case 2:
                    new Payment(this, screen, keypad, paymentProcessor, database).execute();
                    break;
                case 3:
                    new StartWash(this, screen, database).execute();
                    break;
                case 4:
                    screen.displayLine("Gracias por su visita. Adios!");
                    userExited = true;
                    break;
                default:
                    screen.displayLine("Opción inválida.");
            }
        }
        keypad.close();
    }
}
