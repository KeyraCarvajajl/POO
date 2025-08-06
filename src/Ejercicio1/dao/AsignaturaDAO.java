package Ejercicio1.dao;

import Ejercicio1.modelo.Asignatura;

import java.util.List;

public interface AsignaturaDAO {

    // Método para guardar en la memoria la asignatura
    void guardar(Asignatura asignatura);

    // Método para listar las asignaturas y q se guarde en memoria
    List <Asignatura> listar();


}
