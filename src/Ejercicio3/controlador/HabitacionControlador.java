package Ejercicio3.controlador;

import Ejercicio3.dao.HabitacionDAO;
import Ejercicio3.modelo.*;

import java.util.List;

public class HabitacionControlador {

    private HabitacionDAO dao;

    public HabitacionControlador(HabitacionDAO dao) {
        this.dao = dao;
    }

    public void registrarHabitacion(int numero, String tipo, double costoBase) {
        Habitacion habitacion;

        switch (tipo.toLowerCase()) {
            case "estandar":
                habitacion = new Estandar(numero, true, costoBase);
                break;
            case "suite":
                habitacion = new Suite(numero, true, costoBase);
                break;
            case "premium":
                habitacion = new Premium(numero, true, costoBase);
                break;
            default:
                throw new IllegalArgumentException("Tipo de habitación inválido: " + tipo);
        }

        dao.registrar(habitacion);
    }

    public List<Habitacion> obtenerHabitacionesDisponibles() {
        return dao.buscarDisponibles();
    }

    public double calcularCostoReserva(int numeroHabitacion, int noches) {
        Habitacion habitacion = dao.buscarPorNumero(numeroHabitacion);

        if (habitacion != null && habitacion.isDisponible()) {
            return habitacion.calcularCosto() * noches;
        } else {
            throw new IllegalArgumentException("Habitación no disponible o no encontrada: " + numeroHabitacion);
        }
    }

    public Habitacion buscarPorNumero(int numero) {
        return dao.buscarPorNumero(numero);
    }

    public void configurarEventos(){

    }
}
