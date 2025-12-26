package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import es.um.tds.onlyCash.modelo.Categoria;

public class AdaptadorCategoriasJSON implements ICategoriasRepositorio{
	
	private static final String RUTA_FICHERO = "categorias.json";
    private static AdaptadorCategoriasJSON instancia;
    
    
    private ObjectMapper mapper;
    private List<Categoria> categorias;
    
    public static AdaptadorCategoriasJSON getInstance() {
        if (instancia == null) {
            instancia = new AdaptadorCategoriasJSON();
        }
        return instancia;
    }
    
    
    private AdaptadorCategoriasJSON() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        categorias = new LinkedList<>();
        
        cargarDatos();
    }

	@Override
	public void add(Categoria categoria) {
		categorias.add(categoria);
        guardarDatos();
	}

	@Override
	public void remove(Categoria categoria) {
		categorias.removeIf(c -> c.getTipo().equalsIgnoreCase(categoria.getTipo()));
        guardarDatos();
	}

	@Override
	public void update(Categoria entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Categoria> getAll() {
		return Collections.unmodifiableList(categorias);
	}
	
	@Override
    public Categoria getCategoria(String nombre) {
        return categorias.stream()
                .filter(c -> c.getTipo().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }
	
	private void cargarDatos() {
        File fichero = new File(RUTA_FICHERO);
        if (fichero.exists()) {
            try {
                categorias = mapper.readValue(fichero, new TypeReference<List<Categoria>>() {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            inicializarCategoriasPorDefecto();
        }
    }
	
	
	private void inicializarCategoriasPorDefecto() {
        categorias.add(new Categoria("Transporte"));
        categorias.add(new Categoria("Alimentación"));
        categorias.add(new Categoria("Entretenimiento"));
        guardarDatos();
    }

	
	private void guardarDatos() {
        try {
            mapper.writeValue(new File(RUTA_FICHERO), categorias);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
