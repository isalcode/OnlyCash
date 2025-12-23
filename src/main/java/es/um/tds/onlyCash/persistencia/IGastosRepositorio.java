package es.um.tds.onlyCash.persistencia;

import es.um.tds.onlyCash.modelo.Gasto;

public interface IGastosRepositorio extends IRepositorio<Gasto> {
	void recargarDatos();
}
