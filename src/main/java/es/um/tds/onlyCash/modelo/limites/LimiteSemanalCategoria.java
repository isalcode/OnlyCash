package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.repositorios.RepositorioGastos;


@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
@JsonTypeName("SEMANALCATEGORIA")
public class LimiteSemanalCategoria implements ILimite{
	private double cantidad;
	private int id;
	private Categoria categoria;
	private boolean superado;
	private LocalDate fechaSuperacion;
	
	RepositorioGastos repositorio = RepositorioGastos.getInstancia();

	public LimiteSemanalCategoria() {}
	
	@Override
	public boolean calcular() {
		
		double gastoActual = repositorio.cantidadGastosSemanaCategoria(this.categoria);
        

        if (gastoActual <= this.cantidad) {
            this.superado = false; 
            return false; 
        }
        
        
        LocalDate hoy = LocalDate.now();
        
        boolean yaNotificadoEsteMes = this.superado 
                                      && this.fechaSuperacion != null 
                                      && isSameWeek(this.fechaSuperacion, hoy, Locale.UK)
                                      && this.fechaSuperacion.getYear() == hoy.getYear();

        if (yaNotificadoEsteMes) {
            return false; 
        }

        this.superado = true; 
        this.fechaSuperacion = hoy;  
        
        return true;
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
	public double getCantidad() {
		return this.cantidad;
	}
	public Categoria getCategoria() {
		return this.categoria;		
	}
	public String getTextoNotificacion() {
		return "Se ha superado el límite semanal de " + this.cantidad + " € || " + this.categoria;
	}
	public LocalDate getFechaSuperacion() {
		return fechaSuperacion;
	}
	public String getTextoGuardado() {
		return "Límite semanal de " + this.cantidad + " € || " + this.categoria;
	}
	@Override
	public void setId(int id) {
		this.id=id;
	}
	public String getTipo() {
        return "SEMANALCATEGORIA";
    }
	
	public  boolean isSameWeek(LocalDate d1, LocalDate d2, Locale locale) {
	    WeekFields wf = WeekFields.of(locale);
	    //Truncamos ambas fechas al primer día de su semana respectiva
	    LocalDate start1 = d1.with(wf.dayOfWeek(), 1);
	    LocalDate start2 = d2.with(wf.dayOfWeek(), 1);

	    return start1.equals(start2);
	}
	
}
