package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.RepositorioGastos;

public class LimiteSemanalCategoria implements ILimite{
	private double cantidad;
	private int id;
	private Categoria categoria;
	private boolean superado;
	private LocalDate fechaSuperacion;

	@Override
	public boolean calcular() {
		
		boolean superadoYNoNotificado = false;
		
		
		if(RepositorioGastos.cantidadGastosSemanaCategoria(this.categoria) > this.cantidad) {
			superadoYNoNotificado = true;
			this.setFechaSuperacion(LocalDate.now());
		} else {
			this.setSuperado(false);//se vuelve a poner como no superado
		}
			if(this.superado && isSameWeek(this.fechaSuperacion, LocalDate.now(), Locale.UK)) {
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
	
	public  boolean isSameWeek(LocalDate d1, LocalDate d2, Locale locale) {
	    WeekFields wf = WeekFields.of(locale);
	    //Truncamos ambas fechas al primer día de su semana respectiva
	    LocalDate start1 = d1.with(wf.dayOfWeek(), 1);
	    LocalDate start2 = d2.with(wf.dayOfWeek(), 1);

	    return start1.equals(start2);
	}
	
}
