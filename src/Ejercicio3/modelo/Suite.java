package Ejercicio3.modelo;

public class Suite extends Habitacion{

    private double costoBase;

    public Suite(int numero, boolean disponible, double costoBase) {
        super(numero, disponible);
        this.costoBase = costoBase;
    }


    @Override
    public double calcularCosto() {
        return costoBase + 15.0;
    }
}
