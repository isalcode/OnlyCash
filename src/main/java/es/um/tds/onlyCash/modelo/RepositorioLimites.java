package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;

public class RepositorioLimites {
	
private static List<Limite> limites = new LinkedList<>();
	
	public static void guardarLimite(Limite limite) {
        limites.add(limite);
    }
	
	public static List<Limite> getLimites() {
        return new LinkedList<>(limites);
    }
	
	public static Limite buscarLimitePorId(int id) {
		return limites.stream()
				.filter(g -> g.getId() == id)
	            .findFirst()
	            .orElse(null);
	}
	
	public static void borrarLimite(int id) {
		limites.removeIf(l -> l.getId() == id);
	}


}
