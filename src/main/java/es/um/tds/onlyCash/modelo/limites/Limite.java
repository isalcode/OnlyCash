package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.TipoLimite;

public class Limite {

	//propiedades
	private final int id;
	private static int contador = 0;
	private double cantidad;
	private TipoLimite tipo;
	private Categoria categoria = null;
	private boolean superado;
	LocalDate fechaSuperacion;
	
	//constructores
	public Limite(double cantidad, TipoLimite tipo) {
		this.id = contador++;
		this.cantidad = cantidad;
		this.tipo = tipo;
		this.superado = false;
		this.fechaSuperacion = null;
	}
	
	public Limite(double cantidad, TipoLimite tipo, Categoria categoria) {
		this(cantidad, tipo);
		this.categoria = categoria;
	}
	
	//getters y setters

	public double getCantidad() {
		return cantidad;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}
	
	public int getId() {
		return id;
	}
	
	public TipoLimite getTipo() {
		return tipo;
	}
	
	public void setSuperado(boolean superado) {
		this.superado = superado;
	}
	
	public boolean getSuperado() {
		return superado;
	}
	
	public void setFechaSuperacion(LocalDate fechaSuperacion) {
		this.fechaSuperacion = fechaSuperacion;
	}
	
	public LocalDate getFechaSuperacion() {
		return fechaSuperacion;
	}
	
	//métodos
	
	//método para obtener el texto de la notificación cuando un límite se haya superado
	public String getTextoNotificacion() {
		if(this.categoria == null) {
			return "Se ha superado el límite " + this.tipo + " de " + this.cantidad + " €";
		} else {
			return "Se ha superado el límite " + this.tipo + " de " + this.cantidad + " € || " + this.categoria;
		}
		
		
	}
	
	//método para obtener el texto de la notificación cuando un límite se haya superado
		public String getTextoGuardado() {
			if(this.categoria == null) {
				return "Límite " + this.tipo + " de " + this.cantidad + " €";
			} else {
				return "Límite " + this.tipo + " de " + this.cantidad + " € || " + this.categoria;
			}
			
			
		}
	

	
}
