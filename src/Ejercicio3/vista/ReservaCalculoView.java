package Ejercicio3.vista;

import Ejercicio3.controlador.HabitacionControlador;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReservaCalculoView extends JFrame{

    private JTextField txtNumero;
    private JTextField txtNoches;
    private JButton btnCalcularButton;
    private JLabel lblResultado;
    private JPanel panel1;
    private JPanel panel;

    private HabitacionControlador controlador;

    public ReservaCalculoView(){
        setTitle("consulta");
        setContentPane(panel1);
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnCalcularButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });
    }

    public void calcular(){

        try{
            int numero = Integer.parseInt(txtNumero.getText());
            int noches = Integer.parseInt(txtNoches.getText());

            double total = controlador.calcularCostoReserva(numero, noches);
            lblResultado.setText("Total a pagar: $" + String.format("%.2f", total));
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Ingrese un numero valido");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public JTextField getTxtNumero() {
        return txtNumero;
    }

    public JTextField getTxtNoches() {
        return txtNoches;
    }

    public JButton getBtnCalcularButton() {
        return btnCalcularButton;
    }

    public JLabel getLblResultado() {
        return lblResultado;
    }

    public JPanel getPanel() {
        return panel;
    }

    public HabitacionControlador getControlador() {
        return controlador;
    }

    public void setTxtNumero(JTextField txtNumero) {
        this.txtNumero = txtNumero;
    }

    public void setTxtNoches(JTextField txtNoches) {
        this.txtNoches = txtNoches;
    }

    public void setBtnCalcularButton(JButton btnCalcularButton) {
        this.btnCalcularButton = btnCalcularButton;
    }

    public void setLblResultado(JLabel lblResultado) {
        this.lblResultado = lblResultado;
    }

    public void setPanel(JPanel panel) {
        this.panel = panel;
    }

    public void setControlador(HabitacionControlador controlador) {
        this.controlador = controlador;
    }
}
