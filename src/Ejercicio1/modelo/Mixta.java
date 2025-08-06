package Ejercicio1.modelo;

public class Mixta extends Asignatura{

    // Constructor super
    public Mixta(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    // Método de calcular aplicando polimorfismo
    @Override
    public int calcularCargaHorario() {
        return duracionHoras + 2;
    }
}
