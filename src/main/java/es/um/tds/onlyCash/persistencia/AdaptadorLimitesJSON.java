package es.um.tds.onlyCash.persistencia;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public class AdaptadorLimitesJSON implements ILimitesRepositorio{
	
	private static AdaptadorLimitesJSON instancia;
	
	private List<ILimite> limites;
	
	private static final String RUTA_FICHERO = "gastos.json";
	
	private ObjectMapper mapper;
	
	public static AdaptadorLimitesJSON getInstancia() {
		if(instancia==null) {
			instancia = new AdaptadorLimitesJSON();
		}
		return instancia;
	}
	
	private AdaptadorLimitesJSON() {
		limites = new LinkedList<ILimite>();
		mapper = new ObjectMapper();
		
		cargarDatos();
	}

	@Override
	public void add(ILimite limite) {
		limites.add(limite);
		guardarDatos();
		
	}

	@Override
	public void remove(ILimite limite) {
		limites.removeIf(l -> l.getId() == limite.getId());
		guardarDatos();
	}

	@Override
	public void update(ILimite entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ILimite> getAll() {
		return Collections.unmodifiableList(limites);
	}

}
