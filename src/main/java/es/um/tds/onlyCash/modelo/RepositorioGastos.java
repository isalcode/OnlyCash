package es.um.tds.onlyCash.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.persistencia.AdaptadorGastosJSON;
import es.um.tds.onlyCash.persistencia.IGastosRepositorio;

public class RepositorioGastos {

	private static RepositorioGastos instancia;
	private IGastosRepositorio repositorio;
	
	public static RepositorioGastos getInstancia() {
		if(instancia==null) {
			instancia = new RepositorioGastos();
		} return instancia;
	}
	
	private RepositorioGastos() {
        this.repositorio = AdaptadorGastosJSON.getInstancia();
    }
	
	public void registrarGasto(Gasto g) {
        repositorio.add(g);
    }
    
    public List<Gasto> getGastos() {
        return repositorio.getAll();
    }

    public Gasto buscarGastoPorId(int id) {
        return repositorio.getAll().stream()
            .filter(g -> g.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    public  void editarGasto(int id, String descripcion, Categoria categoria, double cantidad, LocalDate fecha) {
		Gasto gasto = buscarGastoPorId(id);
		if(gasto!=null) {
			gasto.setDescripcion(descripcion);
			gasto.setCategoria(categoria);
			gasto.setCantidad(cantidad);
			gasto.setFecha(fecha);
			
			repositorio.update(gasto);
		}
	}

    public  void eliminarGasto(int id) {
        Gasto gasto = buscarGastoPorId(id);
        if(gasto!=null) {
        	repositorio.remove(gasto);
        }
    }
    
    public  List<Gasto> filtrarGastosCategoria(List<Categoria> categorias){
    	return repositorio.getAll().stream()
    			.filter(g->categorias.contains(g.getCategoria()))
                .collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosMeses(List<String> meses){
    	return repositorio.getAll().stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()))
                .collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosMesesCategorias(List<String> meses, List<Categoria> categorias){
    	return repositorio.getAll().stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()) && categorias.contains(g.getCategoria()))
                .collect(Collectors.toList());
    }
    
    public List<Gasto> filtrarGastosIntervaloCategorias(LocalDate fecha1, LocalDate fecha2, List<Categoria> categorias){
    	return repositorio.getAll().stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2) && categorias.contains(g.getCategoria()))
    			.collect(Collectors.toList());
    }
    
    public  List<Gasto> filtrarGastosPorIntervalo(LocalDate fecha1, LocalDate fecha2){
    	return repositorio.getAll().stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2))
    			.collect(Collectors.toList());
    }
    
    public  double cantidadGastosMes() {
    	return repositorio.getAll().stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()))
				.mapToDouble(Gasto::getCantidad)
				.sum();
    }
    
    public double cantidadGastosSemana() {
    	LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return repositorio.getAll().stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana))
                .mapToDouble(Gasto::getCantidad)
                .sum();
    }
    
	public  double cantidadGastosSemanaCategoria(Categoria categoria) {
		LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return repositorio.getAll().stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana) && g.getCategoria().equals(categoria))
                .mapToDouble(Gasto::getCantidad)
                .sum();
	}
	
	public  double cantidadGastosMesCategoria(Categoria categoria) {
		return repositorio.getAll().stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()) && g.getCategoria().equals(categoria))
				.mapToDouble(Gasto::getCantidad)
				.sum();
	}  
	
	
	public boolean esCategoriaEnUso(Categoria categoria) {
	    // Recorremos todos los gastos y miramos si alguno tiene esta categoría
	    return repositorio.getAll().stream()
	            .anyMatch(g -> g.getCategoria().getTipo().equals(categoria.getTipo()));
	}
}
