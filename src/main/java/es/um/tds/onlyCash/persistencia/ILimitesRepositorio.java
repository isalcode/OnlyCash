package es.um.tds.onlyCash.persistencia;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public interface ILimitesRepositorio extends IRepositorio<ILimite>{
	ILimite buscarPorId(int id);

}
