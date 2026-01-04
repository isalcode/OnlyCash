package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import es.um.tds.onlyCash.persistencia.ICategoriasRepositorio;
import es.um.tds.onlyCash.persistencia.ManejadorFicherosJSON;

public class RepositorioCategorias implements ICategoriasRepositorio{
	
	private static RepositorioCategorias instancia;
	private List<Categoria> categorias;
    private static final String RUTA_FICHERO = "categorias.json";
    private ManejadorFicherosJSON manejador = ManejadorFicherosJSON.getInstancia();
	
	public static RepositorioCategorias getInstancia() {
		if(instancia==null) {
			instancia = new RepositorioCategorias();
		} return instancia;
	}
	
	
	private RepositorioCategorias() {
		this.categorias = manejador.cargar(RUTA_FICHERO, new TypeReference<List<Categoria>>() {});
		
		if (this.categorias.isEmpty()) {
            inicializarCategoriasPorDefecto();
        }
    }
	
	
	private void inicializarCategoriasPorDefecto() {
        categorias.add(new Categoria("Transporte"));
        categorias.add(new Categoria("Alimentación"));
        categorias.add(new Categoria("Entretenimiento"));

        guardarCambios();
    }
	
	//guardar en la lista de categorías
	@Override
	public void add(Categoria categoria) {
        categorias.add(categoria);
        guardarCambios();
    }
	
	
	//Metodo remove para cumplir el contrato
	@Override
    public void remove(Categoria categoria) {
        categorias.removeIf(c -> c.getTipo().equals(categoria.getTipo()));
        guardarCambios();
    }
	
	//getter
	@Override
	public  List<Categoria> getAll() {
        return Collections.unmodifiableList(categorias);
    }
	
	//borrar categoría sólo si no tiene gastos
	
	public boolean borrarCategoria(Categoria categoria) {
	    boolean estaEnUso = RepositorioGastos.getInstancia().esCategoriaEnUso(categoria);
	    if (!estaEnUso) {
	        categorias.remove(categoria);
	        guardarCambios();
	        return true;
	    } else {
	        return false;
	    }
	}
	
	
	public List<String> getNombreCategorias(){
		return categorias.stream().
		map(Categoria::getTipo).
		collect(Collectors.toList());
		
	}
	
	//obtener categoría según el nombre
	public Categoria getCategoria(String nombre) {
		return categorias.stream()
                .filter(c -> c.getTipo().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
	}
	
	private void guardarCambios() {
        manejador.guardar(RUTA_FICHERO, categorias);
    }


}
