package Ejercicio2.modelo;

public abstract class TransporteUrbano {

    // Atributos
    protected int codigo;
    protected String nombreComercial;
    protected String tipoTransporte;
    protected double tarifaKilometro;

    // Constructor

    public TransporteUrbano(int codigo, String nombreComercial, String tipoTransporte, double tarifaKilometro) {
        this.codigo = codigo;
        this.nombreComercial = nombreComercial;
        this.tipoTransporte = tipoTransporte;
        this.tarifaKilometro = tarifaKilometro;
    }

    // Método abstracto
    public abstract double totalPagar(double km);

    // Getters y setters

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(String tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }

    public double getTarifaKilometro() {
        return tarifaKilometro;
    }

    public void setTarifaKilometro(double tarifaKilometro) {
        this.tarifaKilometro = tarifaKilometro;
    }
}
