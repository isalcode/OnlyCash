package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;

public class RepositorioCategorias {
	
	private static List<Categoria> categorias = new LinkedList<>(List.of(
		    new Categoria("Transporte"),
		    new Categoria("Alimentación"),
		    new Categoria("Entretenimiento")
		));
	
	
	public static void guardarCategoria(Categoria categoria) {
        categorias.add(categoria);
    }
	
	public static List<Categoria> getCategorias() {
        return new LinkedList<>(categorias);
    }
	
	public static Categoria getCategoria(String nombre) {
		for(Categoria categoria : categorias) {
			if(categoria.getTipo().equals(nombre)) {
				return categoria;
			}
		}
		return null;
	}

}
