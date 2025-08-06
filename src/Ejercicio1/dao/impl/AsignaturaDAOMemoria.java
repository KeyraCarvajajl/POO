package Ejercicio1.dao.impl;

import Ejercicio1.dao.AsignaturaDAO;
import Ejercicio1.modelo.Asignatura;

import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAOMemoria implements AsignaturaDAO {

    // Atributos
    private List<Asignatura> lista = new ArrayList<>();

    // Método
    @Override
    public void guardar(Asignatura asignatura) {
        lista.add(asignatura);
    }

    // Método
    @Override
    public List<Asignatura> listar() {
        return lista;
    }
}
