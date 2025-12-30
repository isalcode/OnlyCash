package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public class AdaptadorLimitesJSON implements ILimitesRepositorio{
	
	private static AdaptadorLimitesJSON instancia;
	
	private List<ILimite> limites;
	
	private static final String RUTA_FICHERO = "limites.json";
	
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
		mapper.enable(SerializationFeature.INDENT_OUTPUT);
		mapper.registerModule(new JavaTimeModule());
		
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
		guardarDatos();
		
	}

	@Override
	public List<ILimite> getAll() {
		return Collections.unmodifiableList(limites);
	}

	@Override
	public ILimite buscarPorId(int id) {
		return limites.stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
	}
	
	
	private void cargarDatos() {
        File fichero = new File(RUTA_FICHERO);
        if (fichero.exists()) {
            try {
                // Gracias a las anotaciones @JsonTypeInfo en la interfaz, 
                // Jackson sabe qué clase concreta instanciar aquí
                limites = mapper.readValue(fichero, new TypeReference<List<ILimite>>() {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void guardarDatos() {
        try {
        	mapper.writerFor(new TypeReference<List<ILimite>>() {})
            .writeValue(new File(RUTA_FICHERO), limites);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
