package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import es.um.tds.onlyCash.modelo.limites.*;
import java.util.List;

import es.um.tds.onlyCash.modelo.limites.Limite;

public class RepositorioLimites {
	
private static List<ILimite> limites = new LinkedList<>();
	
	public static void guardarLimite(ILimite limite) {
        limites.add(limite);
    }
	
	public static List<ILimite> getLimites() {
        return new LinkedList<>(limites);
    }
	
	public static ILimite buscarLimitePorId(int id) {
		return limites.stream()
				.filter(l -> l.getId() == id)
	            .findFirst()
	            .orElse(null);
	}
	
	public static void borrarLimite(int id) {
		limites.removeIf(l -> l.getId() == id);
	}


}
