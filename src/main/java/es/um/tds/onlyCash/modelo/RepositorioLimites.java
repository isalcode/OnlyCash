package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import es.um.tds.onlyCash.modelo.limites.*;
import es.um.tds.onlyCash.persistencia.AdaptadorLimitesJSON;
import es.um.tds.onlyCash.persistencia.ILimitesRepositorio;

import java.util.List;


public class RepositorioLimites {
	
	private static RepositorioLimites instancia;
	private int nextId = 0;
	private ILimitesRepositorio repositorio;
	
	public static RepositorioLimites getInstancia() {
		if(instancia == null) {
			instancia = new RepositorioLimites();
		} return instancia;
	}
	
	private RepositorioLimites() {
		this.repositorio = AdaptadorLimitesJSON.getInstancia();
	}
	
	public void guardarLimite(ILimite limite) {
		limite.setId(nextId);
        nextId++;
        repositorio.add(limite);
    }
	
	public List<ILimite> getLimites() {
        return repositorio.getAll();
    }
	
	public ILimite buscarLimitePorId(int id) {
		return repositorio.buscarPorId(id);
	}
	
	public void borrarLimite(int id) {
		ILimite limite = buscarLimitePorId(id);
		if(limite!=null) {
			repositorio.remove(limite);
		}
	}
	
	public void actualizarLimite(ILimite limite) {
	    repositorio.update(limite);
	}

}
