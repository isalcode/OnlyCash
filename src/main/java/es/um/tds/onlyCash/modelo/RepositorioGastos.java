package es.um.tds.onlyCash.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

public class RepositorioGastos {

	private static List<Gasto> gastos = new LinkedList<>();
	
	public static void guardarGasto(Gasto gasto) {
        gastos.add(gasto);
    }

    public static List<Gasto> getGastos() {
        return new LinkedList<>(gastos);
    }

    public static Gasto buscarGastoPorId(int id) {
        return gastos.stream()
            .filter(g -> g.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    public static void editarGasto(int id, String descripcion, Categoria categoria, double cantidad, LocalDate fecha) {
		Gasto gasto = buscarGastoPorId(id);
		gasto.setDescripcion(descripcion);
		gasto.setCategoria(categoria);
		gasto.setCantidad(cantidad);
		gasto.setFecha(fecha);
	}

    public static void eliminarGasto(int id) {
        gastos.removeIf(g -> g.getId() == id);
    }
    
    public static List<Gasto> filtrarGastosCategoria(List<Categoria> categorias){
    	return categorias.stream()
                .flatMap(c -> c.getGastos().stream())
                .collect(Collectors.toList());
    }
    
    public static List<Gasto> filtrarGastosMeses(List<String> meses){
    	return gastos.stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()))
                .collect(Collectors.toList());
    }
    
    public static List<Gasto> filtrarGastosMesesCategorias(List<String> meses, List<Categoria> categorias){
    	return gastos.stream()
                .filter(g -> meses.contains(g.getFecha().getMonth().toString()) && categorias.contains(g.getCategoria()))
                .collect(Collectors.toList());
    }
    
    public static List<Gasto> filtrarGastosIntervaloCategorias(LocalDate fecha1, LocalDate fecha2, List<Categoria> categorias){
    	return gastos.stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2) && categorias.contains(g.getCategoria()))
    			.collect(Collectors.toList());
    }
    
    public static List<Gasto> filtrarGastosPorIntervalo(LocalDate fecha1, LocalDate fecha2){
    	return gastos.stream()
    			.filter(g -> !g.getFecha().isBefore(fecha1) && !g.getFecha().isAfter(fecha2))
    			.collect(Collectors.toList());
    }
    
    public static double cantidadGastosMes() {
    	return gastos.stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()))
				.mapToDouble(g -> g.getCantidad())
				.sum();
    }
    
    public static double cantidadGastosSemana() {
    	LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return gastos.stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana))
                .mapToDouble(g -> g.getCantidad())
                .sum();
    }
    
	public static double cantidadGastosSemanaCategoria(Categoria categoria) {
		LocalDate hoy = LocalDate.now();

        LocalDate inicioSemana = hoy.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate finSemana = hoy.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        return gastos.stream()
                .filter(g -> !g.getFecha().isBefore(inicioSemana) && !g.getFecha().isAfter(finSemana) && g.getCategoria().equals(categoria))
                .mapToDouble(g -> g.getCantidad())
                .sum();
	}
	
	public static double cantidadGastosMesCategoria(Categoria categoria) {
		return gastos.stream()
                .filter(g -> g.getFecha().getMonth().equals(LocalDate.now().getMonth()) && g.getCategoria().equals(categoria))
				.mapToDouble(g -> g.getCantidad())
				.sum();
	}
    
    
    
    
    
    
}
