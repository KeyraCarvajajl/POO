package Ejercicio2.dao.impl;

import Ejercicio2.dao.ServicioDAO;
import Ejercicio2.modelo.TransporteUrbano;

import java.util.ArrayList;
import java.util.List;

public class ServicioDAOMemoria implements ServicioDAO {

    private List<TransporteUrbano> lista = new ArrayList<>();

    @Override
    public void guardar(TransporteUrbano transporteUrbano) {
        lista.add(transporteUrbano);
    }

    @Override
    public TransporteUrbano buscarPorCodigo(int codigo) {
        for (TransporteUrbano transporteUrbano : lista){
            if (transporteUrbano.getCodigo() == codigo) {
                return transporteUrbano; // Lo encontró
            }
        }
        return null; // no encontró nada
    }

    @Override
    public List<TransporteUrbano> obtenerServicio() {
        return lista;
    }
}
