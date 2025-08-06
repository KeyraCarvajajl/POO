package Ejercicio2.dao;

import Ejercicio2.modelo.TransporteUrbano;

import java.util.List;

public interface ServicioDAO {

    // Metodo para q se guarden los transportes en la memoria
    void guardar(TransporteUrbano transporteUrbano);

    // Metodo para q se busque por codigo desde la memoria
    TransporteUrbano buscarPorCodigo(int codigo);

    // Método para q se guarden en una lista lo registrado
    List<TransporteUrbano> obtenerServicio();
}
