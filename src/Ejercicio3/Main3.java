package Ejercicio3;

import Ejercicio3.controlador.HabitacionControlador;
import Ejercicio3.dao.impl.HabitacionDAOMemoria;
import Ejercicio3.vista.MenuPrincipal;

import javax.swing.*;

public class Main3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HabitacionControlador controlador = new HabitacionControlador(new HabitacionDAOMemoria());
            MenuPrincipal menu = new MenuPrincipal(controlador);
            menu.setVisible(true);
        });
    }
}
