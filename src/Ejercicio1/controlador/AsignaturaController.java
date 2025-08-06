package Ejercicio1.controlador;

import Ejercicio1.dao.AsignaturaDAO;
import Ejercicio1.modelo.Asignatura;
import Ejercicio1.modelo.Mixta;
import Ejercicio1.modelo.Practica;
import Ejercicio1.modelo.Teorica;

import java.util.List;

public class AsignaturaController {

    // Atributos
    private AsignaturaDAO asignaturaDAO;

    // Constructor

    public AsignaturaController(AsignaturaDAO asignaturaDAO) {
        this.asignaturaDAO = asignaturaDAO;
    }

    // Método de registrar
    public void registrar(String nombre, String tipo, int horas){
        Asignatura a;

        switch (tipo.toLowerCase()){
                case "teorica":
                    a = new Teorica(nombre, horas);
                    break;
                case "practica":
                    a = new Practica(nombre, horas);
                    break;
                case "mixta":
                    a = new Mixta(nombre, horas);
                    break;
                default:
                    throw new IllegalArgumentException("Tipo de asignatura no valida" + tipo);
        }
        asignaturaDAO.guardar(a);
    }

    // Método para obtener las asignaturas
    public List<Asignatura> obtenerAsignaturas() {
        return asignaturaDAO.listar();
    }
}
