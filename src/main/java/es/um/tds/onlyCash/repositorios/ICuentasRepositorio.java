	package es.um.tds.onlyCash.repositorios;
	
	import es.um.tds.onlyCash.modelo.CuentaCompartida;
	import es.um.tds.onlyCash.modelo.limites.ILimite;
	
	public interface ICuentasRepositorio extends IRepositorio<CuentaCompartida>{
	
		CuentaCompartida buscarCuentaPorId(int id);
	}
