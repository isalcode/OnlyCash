package es.um.tds.onlyCash.modelo.limites;

import es.um.tds.onlyCash.modelo.Categoria;

public interface ILimite {

	public boolean calcular();
	public int getId();
	public void setSuperado(boolean b);
	public void setCategoria(Categoria c);
	public void setCantidad(double cantidad);
	public boolean getSuperado();
}
