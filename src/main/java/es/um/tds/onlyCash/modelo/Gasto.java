package es.um.tds.onlyCash.modelo;

import java.time.LocalDate;

public class Gasto {
	
	//propiedades
	private  int id;
	private static int contador = 0;
	private String descripcion;
	private double cantidad;
	private LocalDate fecha;
	private Categoria categoria;
	
	//consttuctor vacio para json
	public Gasto() {
		// Jackson necesita esto para instanciar el objeto antes de rellenarlo
	}
	
	//constructor
	public Gasto(String descripcion, Categoria categoria, double cantidad, LocalDate fecha) {
		this.id = contador++;
		this.descripcion = descripcion;
		this.categoria = categoria;
		this.cantidad = cantidad;
		this.fecha = fecha;
	}

	//getters y setters
	public String getDescripcion() {
		return descripcion;
	}

	//metodo par cargar el contador
	public static void establecerContador(int ultimoId) {
		contador = ultimoId + 1;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getCantidad() {
		return cantidad;
	}
	
	public int getId() {
		return this.id;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
	
	

}
