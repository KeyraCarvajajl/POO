package Ejercicio3.vista;

import Ejercicio3.controlador.HabitacionControlador;
import Ejercicio3.modelo.Habitacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class HabitacionConsultaView extends JFrame{
    private JPanel panel1;
    private JButton buscarAhbitacionButton;
    private JTable table1;

    private HabitacionControlador controlador;
    private DefaultTableModel modeloTabla;

    public HabitacionConsultaView(){
        setTitle("Consulta");
        setContentPane(panel1);
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarTabla();

        buscarAhbitacionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consulta();
            }});
    }

    public void setControlador(HabitacionControlador controlador) {
        this.controlador = controlador;
    }

    public void consulta(){
        if (controlador == null) return;

        List<Habitacion> disponibles = controlador.obtenerHabitacionesDisponibles();

        for (Habitacion habitacion : disponibles){

            Object[] fila = {
                    habitacion.getNumero(),
                    habitacion.getClass().getSimpleName(),
                    habitacion.calcularCosto()
            };
            modeloTabla.addRow(fila);
        }
    }

    public void inicializarTabla(){
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Numero");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Costo por noche");
        table1.setModel(modeloTabla);
    }

    public HabitacionControlador getControlador() {
        return controlador;
    }
}
