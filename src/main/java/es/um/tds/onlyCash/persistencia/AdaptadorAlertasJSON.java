package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import es.um.tds.onlyCash.modelo.limites.ILimite;

public class AdaptadorAlertasJSON implements IAlertasRepositorio{
	
	private static AdaptadorAlertasJSON instancia;
	private static final String RUTA_FICHERO = "alertas.json";
	
	
	private List<ILimite> alertas;
    private ObjectMapper mapper;

    public static AdaptadorAlertasJSON getInstancia() {
        if (instancia == null) {
            instancia = new AdaptadorAlertasJSON();
        }
        return instancia;
    }
    
    
    private AdaptadorAlertasJSON() {
        mapper = new ObjectMapper();
        
        // 1. CORRECCIÓN FECHAS: Registramos el módulo para LocalDate
        mapper.registerModule(new JavaTimeModule());
        
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        alertas = new ArrayList<>();
        
        cargarDatos();
    }
    
    
	@Override
	public void add(ILimite alerta) {
		alertas.add(alerta);
		guardarDatos();
	}

	@Override
	public List<ILimite> getAll() {
		return Collections.unmodifiableList(alertas);
	}
	
	private void cargarDatos() {
        File fichero = new File(RUTA_FICHERO);
        if (fichero.exists()) {
            try {
                alertas = mapper.readValue(fichero, new TypeReference<List<ILimite>>() {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
	
	private void guardarDatos() {
        try {
            mapper.writerFor(new TypeReference<List<ILimite>>() {})
                  .writeValue(new File(RUTA_FICHERO), alertas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


	@Override
	public void remove(ILimite alerta) {
		alertas.removeIf(a -> a.getId() == alerta.getId());
        guardarDatos();
	}


	@Override
	public void update(ILimite entidad) {
		guardarDatos();
	}

}
