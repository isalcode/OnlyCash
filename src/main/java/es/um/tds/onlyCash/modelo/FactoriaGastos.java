package es.um.tds.onlyCash.modelo;

import java.time.LocalDate;

public class FactoriaGastos {
	
	public static Gasto crearGasto(String descripcion,Categoria categoria, double cantidad, LocalDate fecha) {
		return new Gasto(descripcion, categoria, cantidad, fecha);
	}

}
