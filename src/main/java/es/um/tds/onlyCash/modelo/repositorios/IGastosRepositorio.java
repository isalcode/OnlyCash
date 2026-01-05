package es.um.tds.onlyCash.modelo.repositorios;

import java.time.LocalDate;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;

public interface IGastosRepositorio extends IRepositorio<Gasto> {


	void editarGasto(int id, String descripcion, Categoria categoria, double cantidad, LocalDate fecha);
}
