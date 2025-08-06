package Ejercicio2.modelo;

public class Bus extends TransporteUrbano{


    public Bus(int codigo, String nombreComercial, double tarifaKilometro) {
        super(codigo, nombreComercial, "Bus", tarifaKilometro);
    }

    @Override
    public double totalPagar(double km) {
        return tarifaKilometro * km;
    }
}
