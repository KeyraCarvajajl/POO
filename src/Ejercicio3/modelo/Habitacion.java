package Ejercicio3.modelo;

public abstract class Habitacion {

    protected int numero;
    protected boolean disponible;

    public Habitacion(int numero, boolean disponible) {
        this.numero = numero;
        this.disponible = disponible;
    }

    public abstract double calcularCosto();

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
