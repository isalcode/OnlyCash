package es.um.tds.onlyCash.modelo.limites;

import java.util.HashMap;
import java.util.Map;


import es.um.tds.onlyCash.controlador.comandos.IComando;

public class FactoriaLimites {
	private static final Map<String, ILimite> limites = new HashMap<>();
	
	static {
		limites.put("mensual", new LimiteMensual());
		limites.put("semanal", new LimiteSemanal());
		limites.put("mensualcategoria", new LimiteMensualCategoria());
		limites.put("semanalcategoria", new LimiteSemanalCategoria());
    }
	
	public static ILimite getLimite(String nombre) {
        return limites.get(nombre.toLowerCase());
    }


}
