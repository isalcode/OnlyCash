package es.um.tds.onlyCash.modelo.repositorios;

import es.um.tds.onlyCash.modelo.Categoria;

public interface ICategoriasRepositorio extends IRepositorio<Categoria>{
	public Categoria getCategoria(String nombre);

}
