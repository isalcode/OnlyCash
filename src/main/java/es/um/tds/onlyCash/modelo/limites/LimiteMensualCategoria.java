package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.RepositorioGastos;

public class LimiteMensualCategoria implements ILimite{
	private double cantidad;
	private int id;
	private boolean superado;
	private Categoria categoria;
	private LocalDate fechaSuperacion;
	
	@Override
	public boolean calcular() {
		
		boolean superadoYNoNotificado = false;
		
		if(RepositorioGastos.cantidadGastosMesCategoria(this.categoria) > this.cantidad) {
				superadoYNoNotificado = true;
				this.setFechaSuperacion(LocalDate.now());
			} else {
				this.setSuperado(false);//se vuelve a poner como no superado
			}
		
		
		if(this.superado && this.fechaSuperacion.getMonth().equals(LocalDate.now().getMonth())) {
			superadoYNoNotificado = false;//ya se ha superado esta misma semana
		} else {
			this.setFechaSuperacion(LocalDate.now());
		}
			
		return superadoYNoNotificado;
	}
	
	public void setSuperado(boolean b) {
		this.superado=b;
	}
	
	public void setFechaSuperacion(LocalDate fecha) {
		this.fechaSuperacion=fecha;
	}
	
	public int getId() {
		return this.id;
	}
	public boolean getSuperado() {
		return this.superado;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	public void setCantidad(double cantidad) {
		this.cantidad=cantidad;
	}
	

}