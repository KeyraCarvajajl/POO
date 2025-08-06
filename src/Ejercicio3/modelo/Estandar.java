package Ejercicio3.modelo;

public class Estandar extends Habitacion{

    private double costoBase;

    public Estandar(int numero, boolean disponible, double costoBase) {
        super(numero, disponible);
        this.costoBase = costoBase;
    }


    @Override
    public double calcularCosto() {
        return costoBase;
    }
}
