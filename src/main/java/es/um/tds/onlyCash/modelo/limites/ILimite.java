package es.um.tds.onlyCash.modelo.limites;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import es.um.tds.onlyCash.modelo.Categoria;


@JsonTypeInfo(
 use = JsonTypeInfo.Id.NAME, 
 include = JsonTypeInfo.As.PROPERTY, 
 property = "tipo"
)

@JsonSubTypes({
 @JsonSubTypes.Type(value = LimiteMensual.class, name = "MENSUAL"),
 @JsonSubTypes.Type(value = LimiteSemanal.class, name = "SEMANAL"),
 @JsonSubTypes.Type(value = LimiteMensualCategoria.class, name = "MENSUALCATEGORIA"),
 @JsonSubTypes.Type(value = LimiteSemanalCategoria.class, name = "SEMANALCATEGORIA"),
 
})

public interface ILimite {

	public boolean calcular();
	public int getId();
	public void setId(int id);
	public void setSuperado(boolean b);
	public void setCategoria(Categoria c);
	public Categoria getCategoria();
	public void setCantidad(double cantidad);
	public double getCantidad();
	public boolean getSuperado();
	@JsonIgnore
	public String getTextoNotificacion();
	@JsonIgnore
	public String getTextoGuardado();
	
}
