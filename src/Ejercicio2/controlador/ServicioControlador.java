package Ejercicio2.controlador;

import Ejercicio2.dao.ServicioDAO;
import Ejercicio2.modelo.BicicletaPublica;
import Ejercicio2.modelo.Bus;
import Ejercicio2.modelo.Taxi;
import Ejercicio2.modelo.TransporteUrbano;

import java.util.List;
import java.util.Locale;

public class ServicioControlador {

    private ServicioDAO dao;

    public ServicioControlador(ServicioDAO dao) {
        this.dao = dao;
    }

    public void registrarServicio(int codigo, String nombre, String tipo, double tarifa){
        TransporteUrbano a;

        switch (tipo.toLowerCase()){
            case "bus":
                a = new Bus(codigo, nombre, tarifa);
                break;
            case "bicicleta publica":
                a = new BicicletaPublica(codigo, nombre, tarifa);
                break;
            case "taxi":
                a = new Taxi(codigo, nombre, tarifa);
                break;
            default:
                throw new IllegalArgumentException("Ingrese un transporte valido" + tipo);
        }
        dao.guardar(a);
    }

    public double simularViaje(int codigo, double km) {
        TransporteUrbano transporte = dao.buscarPorCodigo(codigo);
        if (transporte != null) {
            return transporte.totalPagar(km);
        } else {
            throw new IllegalArgumentException("Transporte no encontrado con código: " + codigo);
        }
    }


    public List<TransporteUrbano> obtenerServicios() {
        return dao.obtenerServicio();
    }

}
