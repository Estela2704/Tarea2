package Tarea2;

public class Planta {
     String nombre;
     String tipo;
     int nivelAgua;

    public Planta(String nombre, String tipo, int nivelAgua) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivelAgua = nivelAgua;
    }

    public void regar() {
        if (nivelAgua < 100) {
            nivelAgua += 20;
            if (nivelAgua > 100) {
                nivelAgua = 100;
            }
            System.out.println(nombre + " ha sido regada. Nivel de agua: " + nivelAgua + "%");
        } else {
            System.out.println(nombre + " ya tiene suficiente agua.");
        }
    }

    public void exponerAlSol() {
        if (nivelAgua > 0) {
            nivelAgua -= 15;
            if (nivelAgua < 0) {
                nivelAgua = 0;
            }
            System.out.println(nombre + " fue expuesta al sol. Nivel de agua: " + nivelAgua + "%");
        } else {
            System.out.println(nombre + " está completamente seca.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Nivel de agua: " + nivelAgua + "%");
    }
}
