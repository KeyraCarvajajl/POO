package Ejercicio2;


import Ejercicio2.controlador.ServicioControlador;
import Ejercicio2.dao.ServicioDAO;
import Ejercicio2.dao.impl.ServicioDAOMemoria;
import Ejercicio2.vista.ServicioTransporteView;
import Ejercicio2.vista.SimulacionViajeView;

public class Main2 {
    public static void main(String[] args) {
        ServicioDAO dao = new ServicioDAOMemoria();
        ServicioControlador controlador = new ServicioControlador(dao);

        ServicioTransporteView registroView = new ServicioTransporteView();
        registroView.setControlador(controlador);
        registroView.setVisible(true);

        SimulacionViajeView simulacionView = new SimulacionViajeView();
        simulacionView.setControlador(controlador);
        simulacionView.setVisible(true);
    }

}
