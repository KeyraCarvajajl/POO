package Ejercicio1.modelo;

public class Teorica extends Asignatura {

    // Constructor super
    public Teorica(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    // Metodo de calcular aplicando polimorfismo
    @Override
    public int calcularCargaHorario() {
        return duracionHoras;
    }
}
