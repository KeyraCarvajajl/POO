package Ejercicio1.modelo;

public class Practica extends Asignatura{

    // Constructor super
    public Practica(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    // Metodo de calcular aplicando polimorfismo
    @Override
    public int calcularCargaHorario() {
        return duracionHoras * 2;
    }
}
