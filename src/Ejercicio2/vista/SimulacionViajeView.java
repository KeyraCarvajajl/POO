package Ejercicio2.vista;

import Ejercicio2.controlador.ServicioControlador;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimulacionViajeView extends JFrame {
    private JPanel panel1;
    private JTextField txtCodigo;
    private JTextField txtKilometros;
    private JButton btnSimular;
    private JLabel lblResultado;

    private ServicioControlador controlador;

    public SimulacionViajeView(){
        setTitle("Simulacion de viaje");
        setContentPane(panel1);
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnSimular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simularViaje();
            }
        });
    }

    public void simularViaje() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            double km = Double.parseDouble(txtKilometros.getText());

            double total = controlador.simularViaje(codigo, km);

            lblResultado.setText("Total a pagar: $" + total);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese valores válidos");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public void setControlador(ServicioControlador controlador) {
        this.controlador = controlador;
    }
}
