package Ejercicio1.modelo;

public abstract class Asignatura {

    // Atributos
    protected String nombre;
    protected int duracionHoras;

    // Constructor
    public Asignatura(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    // Método abstract donde se debe aplicar polimorfismo
    public abstract int calcularCargaHorario();

    // Getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }
}
