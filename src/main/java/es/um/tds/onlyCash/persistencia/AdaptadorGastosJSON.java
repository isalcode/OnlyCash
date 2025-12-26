package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import es.um.tds.onlyCash.modelo.Gasto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


public class AdaptadorGastosJSON implements IGastosRepositorio{
	
	
	private static final String RUTA_FICHERO = "gastos.json";
    
    private ObjectMapper mapper;
	
	private static AdaptadorGastosJSON instancia;
	private List<Gasto> gastos = new ArrayList<>();
	
	public static AdaptadorGastosJSON getInstancia() {
		if(instancia==null) {
			instancia = new AdaptadorGastosJSON();
		} return instancia;
	}
	
	
	private AdaptadorGastosJSON() {
		gastos = new ArrayList<>();

        mapper = new ObjectMapper();
        
        mapper.registerModule(new JavaTimeModule());
        
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        
        cargarDatos();
    }

	@Override
	public void add(Gasto gasto) {
		gastos.add(gasto);
        guardarDatos();
		
	}

	@Override
	public void remove(Gasto gasto) {
		gastos.removeIf(g -> g.getId() == gasto.getId());
        guardarDatos();
		
	}

	@Override
	public void update(Gasto gastoMod) {
		for (int i = 0; i < gastos.size(); i++) {
            if (gastos.get(i).getId() == gastoMod.getId()) {
                gastos.set(i, gastoMod);
                break;
            }
        }
		
	}

	@Override
	public List<Gasto> getAll() {
		return Collections.unmodifiableList(gastos);
	}

	public void cargarDatos() {
		File fichero = new File(RUTA_FICHERO);
		if (fichero.exists()) {
			try {
				gastos = mapper.readValue(fichero, new TypeReference<List<Gasto>>() {});
				
				if (!gastos.isEmpty()) {
					int maxId = gastos.stream()
									  .mapToInt(Gasto::getId)
									  .max()
									  .orElse(0);
					Gasto.establecerContador(maxId);
				}
				
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	private void guardarDatos() {
        try {
            // escribir los gastos en el fichero
            mapper.writeValue(new File(RUTA_FICHERO), gastos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	
	public void recargarDatos() {
        cargarDatos();
    }

}
