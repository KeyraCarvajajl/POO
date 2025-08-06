package Ejercicio3.dao;

import Ejercicio3.modelo.Habitacion;

import java.util.List;

public interface HabitacionDAO {

    void registrar(Habitacion habitacion);

    Habitacion buscarPorNumero(int numero);

    List<Habitacion> buscarDisponibles();

}
