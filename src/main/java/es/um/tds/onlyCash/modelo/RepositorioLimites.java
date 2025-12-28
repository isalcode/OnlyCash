package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import es.um.tds.onlyCash.modelo.limites.*;
import es.um.tds.onlyCash.persistencia.AdaptadorLimitesJSON;

import java.util.List;


public class RepositorioLimites {
	
	private static RepositorioLimites instancia;
	
	private AdaptadorLimitesJSON repositorio;
	
	public static RepositorioLimites getInstancia() {
		if(instancia == null) {
			instancia = new RepositorioLimites();
		} return instancia;
	}
	
	private RepositorioLimites() {
		this.repositorio = AdaptadorLimitesJSON.getInstancia();
	}
	
	public void guardarLimite(ILimite limite) {
        repositorio.add(limite);
    }
	
	public List<ILimite> getLimites() {
        return repositorio.getAll();
    }
	
	public ILimite buscarLimitePorId(int id) {
		return repositorio.getAll().stream()
				.filter(l -> l.getId() == id)
	            .findFirst()
	            .orElse(null);
	}
	
	public void borrarLimite(int id) {
		ILimite limite = buscarLimitePorId(id);
		if(limite!=null) {
			repositorio.remove(limite);
		}
	}
	
	public void guardarDatos() {
		
	}

	
	public void cargarDatos() {
		
	}

}
