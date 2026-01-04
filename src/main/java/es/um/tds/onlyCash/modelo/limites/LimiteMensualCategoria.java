package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.repositorios.RepositorioGastos;


@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
@JsonTypeName("MENSUALCATEGORIA")
public class LimiteMensualCategoria implements ILimite{
	private double cantidad;
	private int id;
	private boolean superado;
	private Categoria categoria;
	private LocalDate fechaSuperacion;
	
	RepositorioGastos repositorio = RepositorioGastos.getInstancia();
	
	public LimiteMensualCategoria() {}
	
	@Override
	public boolean calcular() {
		
		double gastoActual = repositorio.cantidadGastosMesCategoria(this.categoria);
        

        if (gastoActual <= this.cantidad) {
            this.superado = false; 
            return false; 
        }
        
        
        LocalDate hoy = LocalDate.now();
        
        boolean yaNotificadoEsteMes = this.superado 
                                      && this.fechaSuperacion != null 
                                      && this.fechaSuperacion.getMonth().equals(hoy.getMonth())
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
	public LocalDate getFechaSuperacion() {
		return fechaSuperacion;
	}
	public double getCantidad() {
		return this.cantidad;
	}
	public Categoria getCategoria() {
		return this.categoria;		
	}
	public String getTextoNotificacion() {
		return "Se ha superado el límite mensual de " + this.cantidad + " € || " + this.categoria;
	}
	public String getTextoGuardado() {
		return "Límite mensual de " + this.cantidad + " € || " + this.categoria;
	}
	@Override
	public void setId(int id) {
		this.id=id;
	}
	public String getTipo() {
        return "MENSUALCATEGORIA";
    }
	

}