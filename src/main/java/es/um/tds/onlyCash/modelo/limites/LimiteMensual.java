package es.um.tds.onlyCash.modelo.limites;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.repositorios.RepositorioGastos;


@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
@JsonTypeName("MENSUAL")
public class LimiteMensual implements ILimite{
	private double cantidad;
	private int id;
	private boolean superado;
	private LocalDate fechaSuperacion;
	
	RepositorioGastos repositorio = RepositorioGastos.getInstancia();
	
	
	public LimiteMensual() {}
	
	@Override
	public boolean calcular() {
		
		double gastoActual = repositorio.cantidadGastosMes();
        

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
	}
	public void setCantidad(double cantidad) {
		this.cantidad=cantidad;
	}
	public double getCantidad() {
		return this.cantidad;
	}
	public LocalDate getFechaSuperacion() {
		return fechaSuperacion;
	}
	public Categoria getCategoria() {
		return null;		
	}
	public String getTextoNotificacion() {
		return "Se ha superado el límite mensual de " + this.cantidad + " €";
	}
	public String getTextoGuardado() {
		return "Límite mensual de " + this.cantidad + " €";
	}
	
	public String getTipo() {
        return "MENSUAL";
    }

	@Override
	public void setId(int id) {
		this.id=id;
	}

}
