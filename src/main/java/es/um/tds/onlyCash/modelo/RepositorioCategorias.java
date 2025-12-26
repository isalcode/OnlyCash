package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.persistencia.AdaptadorCategoriasJSON;
import es.um.tds.onlyCash.persistencia.ICategoriasRepositorio;

public class RepositorioCategorias {
	
	private static RepositorioCategorias instancia;
	private ICategoriasRepositorio repositorio;
	
	
	public static RepositorioCategorias getInstancia() {
		if(instancia==null) {
			instancia = new RepositorioCategorias();
		} return instancia;
	}
	
	
	private RepositorioCategorias() {
        this.repositorio= AdaptadorCategoriasJSON.getInstance();
    }
	
	//guardar en la lista de categorías
	public void guardarCategoria(Categoria categoria) {
        repositorio.add(categoria);
    }
	
	//getter
	public  List<Categoria> getCategorias() {
        return repositorio.getAll();
    }
	
	//borrar categoría sólo si no tiene gastos
	public boolean borrarCategoria(Categoria categoria) {
	    boolean estaEnUso = RepositorioGastos.getInstancia().esCategoriaEnUso(categoria);

	    if (!estaEnUso) {
	        repositorio.remove(categoria);
	        return true;
	    } else {
	        return false;
	    }
	}
	
	
	public List<String> getNombreCategorias(){
		return repositorio.getAll().stream().
		map(Categoria::getTipo).
		collect(Collectors.toList());
		
	}
	
	//obtener categoría según el nombre
	public Categoria getCategoria(String nombre) {
		return repositorio.getCategoria(nombre);
	}

}
