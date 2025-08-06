package Ejercicio3.dao.impl;

import Ejercicio3.dao.HabitacionDAO;
import Ejercicio3.modelo.Habitacion;

import java.util.ArrayList;
import java.util.List;

public class HabitacionDAOMemoria implements HabitacionDAO {

    private List<Habitacion> lista = new ArrayList<>();

    @Override
    public void registrar(Habitacion habitacion) {
        lista.add(habitacion);
    }

    @Override
    public Habitacion buscarPorNumero(int numero) {
        for (Habitacion habitacion : lista){
            if (habitacion.getNumero() == numero){
                return habitacion;
            }
        }
        return  null;
    }

    @Override
    public List<Habitacion> buscarDisponibles() {
        List<Habitacion> disponibles = new ArrayList<>();
        for (Habitacion h : lista) {
            if (h.isDisponible()) {
                disponibles.add(h);
            }
        }
        return disponibles;
    }
}
