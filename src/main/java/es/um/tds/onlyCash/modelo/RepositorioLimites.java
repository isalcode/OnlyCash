package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import es.um.tds.onlyCash.modelo.limites.*;
import es.um.tds.onlyCash.persistencia.ILimitesRepositorio;
import es.um.tds.onlyCash.persistencia.ManejadorFicherosJSON;

import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;


public class RepositorioLimites implements ILimitesRepositorio{
	
	private static RepositorioLimites instancia;
	private List<ILimite> limites;
    private static final String RUTA_FICHERO = "limites.json";
    private ManejadorFicherosJSON manejador = ManejadorFicherosJSON.getInstancia();
    private int nextId = 0;

	
	public static RepositorioLimites getInstancia() {
		if(instancia == null) {
			instancia = new RepositorioLimites();
		} return instancia;
	}
	
	private RepositorioLimites() {
		this.limites = manejador.cargar(RUTA_FICHERO, new TypeReference<List<ILimite>>() {});
		
		if (!limites.isEmpty()) {
            int maxId = limites.stream()
                               .mapToInt(ILimite::getId)
                               .max()
                               .orElse(0);
            this.nextId = maxId + 1;
        } else {
            this.nextId = 0;
        }
	}
	
	@Override
	public void add(ILimite limite) {
		limite.setId(nextId);
        nextId++;
        limites.add(limite);
        guardarCambios();
    }
	
	@Override
	public List<ILimite> getAll() {
        return Collections.unmodifiableList(limites);
    }
	
	@Override
	public ILimite buscarLimitePorId(int id) {
		return limites.stream()
				.filter(l -> l.getId() == id)
				.findFirst()
				.orElse(null);
	}
	
	public void borrarLimitePorId(int id) {
		ILimite limite = buscarLimitePorId(id);
		if(limite!=null) {
			this.remove(limite);
		}
	}
	
	@Override
	public void remove(ILimite limite) {
		limites.remove(limite);
		guardarCambios();
	}
	
	
	private void guardarCambios() {
        manejador.guardar(RUTA_FICHERO, limites);
    }

	@Override
	public void actualizarLimite(ILimite limite) {
		guardarCambios();
		
	}




}
