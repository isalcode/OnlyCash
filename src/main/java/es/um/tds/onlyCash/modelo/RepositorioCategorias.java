package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class RepositorioCategorias {
	
	private static List<Categoria> categorias = new LinkedList<>(List.of(
		    new Categoria("Transporte"),
		    new Categoria("Alimentación"),
		    new Categoria("Entretenimiento")
		));
	
	//guardar en la lista de categorías
	public static void guardarCategoria(Categoria categoria) {
        categorias.add(categoria);
    }
	
	//getter
	public static List<Categoria> getCategorias() {
        return new LinkedList<>(categorias);
    }
	
	//borrar categoría sólo si no tiene gastos
	public static boolean borrarCategoria (Categoria categoria) {
		if(categoria.getGastos().size() == 0) {
			return categorias.remove(categoria);
		} else {
			return false;
		}
	}
	
	
	public static List<String> getNombreCategorias(){
		return categorias.stream().
		map(c -> c.getTipo()).
		collect(Collectors.toList());
		
	}
	
	//obtener categoría según el nombre
	public static Categoria getCategoria(String nombre) {
		for(Categoria categoria : categorias) {
			if(categoria.getTipo().equalsIgnoreCase(nombre)) {
				return categoria;
			}
		}
		return null;
	}

}
