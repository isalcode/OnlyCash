package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class Categoria {
	
	//propiedades
	private String tipo;
	private List<Gasto> gastos;
	private final int id;
	private static int contador = 0;
	
	//constructor
	public Categoria(String nombre) {
		this.id = contador++;
		tipo = nombre;
		gastos = new LinkedList<>();
	}

	//getters y setters
	public String getTipo() {
		return tipo;
	}
	
	public List<Gasto> getGastos(){
		return Collections.unmodifiableList(gastos);
	}
	
	public void setGastos(List<Gasto> gastos) {
		this.gastos = gastos;
	}
	
	public void addGasto(Gasto gasto) {
		gastos.add(gasto);
	}
	
	public void borrarGasto(Gasto gasto) {
		gastos.remove(gasto);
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
