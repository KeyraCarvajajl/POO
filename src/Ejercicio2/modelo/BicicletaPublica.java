package Ejercicio2.modelo;

public class BicicletaPublica extends TransporteUrbano{

    public BicicletaPublica(int codigo, String nombreComercial, double tarifaKilometro) {
        super(codigo, nombreComercial, "Bicicleta Publica", tarifaKilometro);
    }

    @Override
    public double totalPagar(double km) {
        if (km <= 2){
            return 0.0; // primeros 2 km gratis
        } else {
            return tarifaKilometro * (km - 2); // cobra desde el km 3 en adelante
        }
    }
}
