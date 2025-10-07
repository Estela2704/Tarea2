package Tarea2;

public class TelefonoMain {
    public static void main(String[] args) {
        Telefono miTelefono = new Telefono("Samsung", "942531876", 50);

        miTelefono.mostrarInfo();
        miTelefono.hacerLlamada("965234185");
        miTelefono.cargar();
    }
}
