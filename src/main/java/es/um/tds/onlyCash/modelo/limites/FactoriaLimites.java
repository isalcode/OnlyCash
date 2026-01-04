package es.um.tds.onlyCash.modelo.limites;

import java.util.HashMap;
import java.util.Map;



import es.um.tds.onlyCash.controlador.comandos.IComando;
import es.um.tds.onlyCash.modelo.importacion.FactoriaImportadores;


public class FactoriaLimites {
	private static final Map<String, ILimite> limites = new HashMap<>();
	
	private static FactoriaLimites instancia;
	
	public static FactoriaLimites getInstancia() {
		if(instancia==null) {
			instancia = new FactoriaLimites();
		} return instancia;
	}
	
	private FactoriaLimites() {}
	
	static {
		limites.put("mensual", new LimiteMensual());
		limites.put("semanal", new LimiteSemanal());
		limites.put("mensualcategoria", new LimiteMensualCategoria());
		limites.put("semanalcategoria", new LimiteSemanalCategoria());
    }
	
	public ILimite getLimite(String nombre) {
		switch (nombre.toLowerCase()) {
        case "mensual": return new LimiteMensual();
        case "semanal": return new LimiteSemanal();
        case "mensualcategoria": return new LimiteMensualCategoria();
        case "semanalcategoria": return new LimiteSemanalCategoria();
        default: return null;
		}
	}

}
