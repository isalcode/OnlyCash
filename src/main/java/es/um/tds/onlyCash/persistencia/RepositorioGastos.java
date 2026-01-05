package es.um.tds.onlyCash.persistencia;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.repositorios.IGastosRepositorio;

public class RepositorioGastos implements IGastosRepositorio{

	private static RepositorioGastos instancia;
	private List<Gasto> gastos;
    private static final String RUTA_FICHERO = "gastos.json";
    private ManejadorFicherosJSON manejador = ManejadorFicherosJSON.getInstancia();

	
	public static RepositorioGastos getInstancia() {
		if(instancia==null) {
			instancia = new RepositorioGastos();
		} return instancia;
	}
	
	private RepositorioGastos() {
        this.gastos = manejador.cargar(RUTA_FICHERO, new TypeReference<List<Gasto>>() {});
        
        if (!gastos.isEmpty()) {
            int maxId = gastos.stream()
                              .mapToInt(Gasto::getId)
                              .max()
                              .orElse(0);
            
            Gasto.establecerContador(maxId);
        }
    }
	
	@Override
	public void add(Gasto g) {
        gastos.add(g);
        guardarCambios();
    }
    
	@Override
    public List<Gasto> getAll() {
        return Collections.unmodifiableList(gastos);
    }

    public Gasto buscarGastoPorId(int id) {
        return gastos.stream()
            .filter(g -> g.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    @Override
    public void editarGasto(int id, String descripcion, Categoria categoria, double cantidad, LocalDate fecha) {
		Gasto gasto = buscarGastoPorId(id);
		if(gasto!=null) {
			gasto.setDescripcion(descripcion);
			gasto.setCategoria(categoria);
			gasto.setCantidad(cantidad);
			gasto.setFecha(fecha);
			
			guardarCambios();
		}
	}

    @Override
    public  void remove(Gasto gasto) {
    	gastos.removeIf(g -> g.getId() == gasto.getId());
        guardarCambios();
    }
    
    private void guardarCambios() {
        manejador.guardar(RUTA_FICHERO, gastos);
    }
    
    public  List<Gasto> filtrarGastosCategoria(List<Categoria> categorias){
    	return gastos.stream()
    			.filter(g->categorias.contains(g.getCategoria()))
                .collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosMeses(List<String> meses){
    	return gastos.stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()))
                .collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosMesesCategorias(List<String> meses, List<Categoria> categorias){
    	return gastos.stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()) && categorias.contains(g.getCategoria()))
                .collect(Collectors.toList());
    }
    
    public List<Gasto> filtrarGastosIntervaloCategorias(LocalDate fecha1, LocalDate fecha2, List<Categoria> categorias){
    	return gastos.stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2) && categorias.contains(g.getCategoria()))
    			.collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosPorIntervalo(LocalDate fecha1, LocalDate fecha2){
    	return gastos.stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2))
    			.collect(Collectors.toList());
    }
    
    public  double cantidadGastosMes() {
    	return gastos.stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()))
				.mapToDouble(Gasto::getCantidad)
				.sum();
    }
    
    public double cantidadGastosSemana() {
    	LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return gastos.stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana))
                .mapToDouble(Gasto::getCantidad)
                .sum();
    }
    
	public  double cantidadGastosSemanaCategoria(Categoria categoria) {
		LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return gastos.stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana) && g.getCategoria().equals(categoria))
                .mapToDouble(Gasto::getCantidad)
                .sum();
	}
	
	public  double cantidadGastosMesCategoria(Categoria categoria) {
		return gastos.stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()) && g.getCategoria().equals(categoria))
				.mapToDouble(Gasto::getCantidad)
				.sum();
	}  
	
	
	public boolean esCategoriaEnUso(Categoria categoria) {
	    // Recorremos todos los gastos y miramos si alguno tiene esta categoría
	    return gastos.stream()
	            .anyMatch(g -> g.getCategoria().getTipo().equals(categoria.getTipo()));
	}

}
