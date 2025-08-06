package Ejercicio2.modelo;

public class Taxi extends TransporteUrbano{

    // Constructor super
    public Taxi(int codigo, String nombreComercial, double tarifaKilometro) {
        super(codigo, nombreComercial, "Taxi", tarifaKilometro);
    }

    // Método heredado
    @Override
    public double totalPagar(double km) {
        return (tarifaKilometro * km) + 1.50;
    }
}
