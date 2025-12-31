package es.um.tds.onlyCash.persistencia;

import es.um.tds.onlyCash.modelo.CuentaCompartida;

public interface ICuentasRepositorio extends IRepositorio<CuentaCompartida>{

	CuentaCompartida bucarPorId(int id);
}
