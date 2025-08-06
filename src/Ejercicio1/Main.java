package Ejercicio1;


import Ejercicio1.controlador.AsignaturaController;
import Ejercicio1.dao.AsignaturaDAO;
import Ejercicio1.dao.impl.AsignaturaDAOMemoria;
import Ejercicio1.vista.AsignaturaView;

public class Main {
    public static void main (String[] args){

        AsignaturaDAO dao = new AsignaturaDAOMemoria();
        AsignaturaController controller = new AsignaturaController(dao);
        AsignaturaView vista = new AsignaturaView();
        vista.setAsignaturaController(controller);
        vista.setVisible(true);
    }
}
