package es.um.tds.onlyCash.modelo;

public class FactoriaCategorias {
	
	public static Categoria crearCategoria(String nombre) {
		return new Categoria(nombre);
	}

}
