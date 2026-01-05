package es.um.tds.onlyCash.modelo.repositorios;

import java.util.List;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public interface IAlertasRepositorio extends IRepositorio<ILimite>{
	void add(ILimite alerta);
	List<ILimite> getAll();

}
