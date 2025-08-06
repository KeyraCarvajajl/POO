package Ejercicio1.vista;

import Ejercicio1.controlador.AsignaturaController;
import Ejercicio1.modelo.Asignatura;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AsignaturaView extends JFrame{

    // Componentes de la interfaz gráfica
    private JPanel panel1;
    private JLabel lblAsignatura;
    private JTextField txtAsignatura;
    private JTextField txtHoras;
    private JLabel lblHoras;
    private JTable tblAsignatura;
    private JComboBox cbxAsignatura;
    private JButton btnRegistrar;

    // Atributo del controlador para almacenar los datos
    private AsignaturaController asignaturaController;

    // Atributo de default para el contenido de la tabla
    private DefaultTableModel modeloTabla;

    // Constructor de la vista
    public AsignaturaView() {

        // Titulo de la ventana
        setTitle("Sistema de registro de calificaciones");

        // Establlece el panel como contenido principal
        setContentPane(panel1);

        // Tamaño de la ventana
        setSize(400, 400);

        // Cierra solo esta ventana no toda la app
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Centra la ventana
        setLocationRelativeTo(null);

        inicializarTabla();
        llenarComboBox();

        // Evento para q funcione el boton de registrar
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarAsignatura();                    // Llama al método para registrar
            }
        });
    }

    //Conecta la vista con el controlador
    public void setAsignaturaController(AsignaturaController asignaturaController) {
        this.asignaturaController = asignaturaController;
    }

    // Metodo para poner los datos de la tabla
    public void inicializarTabla() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Horas");
        modeloTabla.addColumn("Calcular Horario");
        tblAsignatura.setModel(modeloTabla);
    }

    // Opciones del combo box
    public void llenarComboBox(){
        cbxAsignatura.addItem("Teorica");
        cbxAsignatura.addItem("Practica");
        cbxAsignatura.addItem("Mixta");

    }

    // Método para registrar la asignatura
    public void registrarAsignatura(){

        try {
            // Toma el campo de nombre
            String nombre = txtAsignatura.getText();

            // Toma el campo de tipo de asignatura
            String tipo = cbxAsignatura.getSelectedItem().toString();

            // Convierte el texto de horas en int
            int horas = Integer.parseInt(txtHoras.getText());

            // Envía los datos al controlador
            asignaturaController.registrar(nombre, tipo, horas);

            // Muestra la lista actualizada
            mostrarTabla();
            limpiarCampos();

        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Ingrese un numero valido de horas");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // Método para mostrar la tabla actualizada
    public void mostrarTabla(){
        modeloTabla.setRowCount(0);

        // Pide la lista al controlador
        List<Asignatura> lista = asignaturaController.obtenerAsignaturas();
        for (Asignatura asignatura : lista){
            Object[] fila = {
                asignatura.getNombre(),
                asignatura.getClass().getSimpleName(),
                asignatura.getDuracionHoras(), // Muestra el tipo real: Teorica, Practica
                asignatura.calcularCargaHorario()
            };
            // Añade fila a la tabla
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarCampos() {
        txtAsignatura.setText("");
        txtHoras.setText("");
        cbxAsignatura.setSelectedIndex(0); // Vuelve a seleccionar "Teorica"
    }
}
