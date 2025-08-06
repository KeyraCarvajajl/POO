package Ejercicio3.modelo;

public class Premium extends Habitacion{

    private double costoBase;

    public Premium(int numero, boolean disponible, double costoBase) {
        super(numero, disponible);
        this.costoBase = costoBase;
    }


    @Override
    public double calcularCosto() {
        return costoBase + 50.0;
    }
}
