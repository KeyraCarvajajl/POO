package Ejercicio3.vista;

import Ejercicio3.controlador.HabitacionControlador;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HabitacionRegistroView extends JFrame{
    private JTextField txtNumero;
    private JComboBox cbxTipo;
    private JTextField txtCostoBase;
    private JButton btnRegistrar;
    private JPanel panel;

    private HabitacionControlador controlador;

    public HabitacionRegistroView(){
        setTitle("Registrar Habitación");
        setContentPane(panel);
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        llenarComboBox();

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrar();
            }
        });
    }

    public void setControlador(HabitacionControlador controlador) {
        this.controlador = controlador;
    }

    public void registrar(){

        try {
            int numero = Integer.parseInt(txtNumero.getText());
            String tipo = cbxTipo.getSelectedItem().toString();
            double costo = Double.parseDouble(txtCostoBase.getText());

            controlador.registrarHabitacion(numero, tipo, costo);

            JOptionPane.showMessageDialog(this, "Habitacion registrada correctamente");
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Por favor ingrese un numero valido");
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public void llenarComboBox(){
        cbxTipo.addItem("Premium");
        cbxTipo.addItem("Suite");
        cbxTipo.addItem("Estandar");
    }

    public JTextField getTxtNumero() {
        return txtNumero;
    }

    public JComboBox getCbxTipo() {
        return cbxTipo;
    }

    public JTextField getTxtCostoBase() {
        return txtCostoBase;
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public HabitacionControlador getControlador() {
        return controlador;
    }
}
