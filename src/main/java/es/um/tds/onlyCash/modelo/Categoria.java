package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;

public class Categoria {
	
	//propiedades
	private String tipo;
	private List<Gasto> gastos;
	
	//constructor
	public Categoria(String nombre) {
		tipo = nombre;
		gastos = new LinkedList<>();
	}

	//getters y setters
	public String getTipo() {
		return tipo;
	}
	
	public List<Gasto> getGastos(){
		return new LinkedList<>(gastos);
	}
	
	public void setGastos(List<Gasto> gastos) {
		this.gastos = gastos;
	}

	@Override
	public String toString() {
		return tipo;
	}
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Categoria)) return false;
        Categoria c = (Categoria) o;
        return tipo.equalsIgnoreCase(c.tipo);
    }
	
}
