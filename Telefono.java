package Tarea2;

public class Telefono {
    String marca;
    String numero;
    int nivelBateria;

    public Telefono(String marca, String numero, int nivelBateria) {
        this.marca = marca;
        this.numero = numero;
        this.nivelBateria = nivelBateria;
    }

    public void hacerLlamada(String destino) {
        if (nivelBateria >= 10) {
            System.out.println("Llamando a " + destino + " desde " + numero + "...");
            nivelBateria -= 10; // Cada llamada consume 10%
        } else {
            System.out.println("Batería insuficiente para hacer una llamada.");
        }
    }

    public void cargar() {
        if (nivelBateria < 100) {
            System.out.println("Cargando el teléfono...");
            nivelBateria = 100;
            System.out.println("Batería completamente cargada.");
        } else {
            System.out.println("La batería ya está al 100%.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Número: " + numero);
        System.out.println("Nivel de batería: " + nivelBateria + "%");
    }

    public int getNivelBateria() {
        return nivelBateria;
    }
}
