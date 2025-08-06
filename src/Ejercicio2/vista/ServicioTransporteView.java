package Ejercicio2.vista;

import Ejercicio2.controlador.ServicioControlador;
import Ejercicio2.modelo.TransporteUrbano;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ServicioTransporteView extends JFrame{
    private JPanel panel1;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox cbxTipo;
    private JTextField txtTarifa;
    private JButton btnRegistrar;
    private JTable table1;

    private ServicioControlador controlador;
    private DefaultTableModel modeloTabla;

    public ServicioTransporteView(){
        setTitle("Plataforma de transporte Urbano");
        setContentPane(panel1);
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarTabla();
        llenarComboBox();

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarServicio();
            }
        });

        cbxTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tipo = cbxTipo.getSelectedItem().toString();
                switch (tipo) {
                    case "Taxi":
                        txtTarifa.setText("0.30");
                        break;
                    case "Bus":
                        txtTarifa.setText("0.25");
                        break;
                    case "Bicicleta Publica":
                        txtTarifa.setText("0.10");
                        break;
                }
            }
        });

    }

    public void setControlador(ServicioControlador controlador) {
        this.controlador = controlador;
    }

    public void inicializarTabla(){
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Codigo");
        modeloTabla.addColumn("Nombre Comercial");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Tarifa X Km");
        table1.setModel(modeloTabla);
    }

    public void llenarComboBox(){
        cbxTipo.addItem("Taxi");
        cbxTipo.addItem("Bus");
        cbxTipo.addItem("Bicicleta Publica");

    }

    public void registrarServicio(){

        try {
            // Paso1: obtener los datos del formulario
            int codigo = Integer.parseInt(txtCodigo.getText());
            String nombre = txtNombre.getText();
            String tipo = cbxTipo.getSelectedItem().toString();
            double tarifa = Double.parseDouble(txtTarifa.getText());

            // Paso2: llamar al controlador
            controlador.registrarServicio(codigo, nombre, tipo, tarifa);

            // Paso3: actualizar la tabla
            modeloTabla.setRowCount(0);

            mostrarTabla();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un numero valido");
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public void mostrarTabla() {
        modeloTabla.setRowCount(0);

        List<TransporteUrbano> lista = controlador.obtenerServicios();

        for (TransporteUrbano servicio : lista) {
            Object[] fila = {
                    servicio.getCodigo(),
                    servicio.getNombreComercial(),
                    servicio.getTipoTransporte(),
                    servicio.getTarifaKilometro()
            };
            modeloTabla.addRow(fila);
        }
    }

}


