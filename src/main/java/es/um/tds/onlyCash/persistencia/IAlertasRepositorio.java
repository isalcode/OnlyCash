package es.um.tds.onlyCash.persistencia;

import java.util.List;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public interface IAlertasRepositorio {
	void add(ILimite alerta);
	List<ILimite> getAll();

}
