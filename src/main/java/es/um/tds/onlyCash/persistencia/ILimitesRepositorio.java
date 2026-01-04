package es.um.tds.onlyCash.persistencia;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public interface ILimitesRepositorio extends IRepositorio<ILimite>{
	void actualizarLimite(ILimite limite);
	ILimite buscarLimitePorId(int id);

}
