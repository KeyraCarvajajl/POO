package Ejercicio3.vista;

import Ejercicio3.controlador.HabitacionControlador;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame {
    private JPanel panel1;
    private JButton bntRegistrarHabitacion;
    private JButton btnDisponibilidad;
    private JButton btnCalcular;

    // SIEMPRE HAY Q TENER UN ATRIBUTO DEL CONTROLADOR
    private HabitacionControlador controlador;

    // ATRIBUTOS DE LAS VENTANAS INSTANCIADAS
    private HabitacionConsultaView consulta;
    private HabitacionRegistroView registro;
    private ReservaCalculoView reserva;

    public MenuPrincipal(HabitacionControlador controlador){

        setTitle("Sistema de Gestión Hotelera");
        setContentPane(panel1);
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.controlador = controlador;

        registro = new HabitacionRegistroView();
        registro.setControlador(controlador);

        consulta = new HabitacionConsultaView();
        consulta.setControlador(controlador);

        reserva = new ReservaCalculoView();
        reserva.setControlador(controlador);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reserva.setVisible(true);
            }
        });

        btnDisponibilidad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consulta.setVisible(true);
            }
        });

        bntRegistrarHabitacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registro.setVisible(true);
            }
        });
    }
}
