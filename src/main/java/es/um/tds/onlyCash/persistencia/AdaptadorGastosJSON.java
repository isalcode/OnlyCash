package es.um.tds.onlyCash.persistencia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import es.um.tds.onlyCash.modelo.Gasto;

public class AdaptadorGastosJSON implements IGastosRepositorio{
	
	private static AdaptadorGastosJSON instancia;
	private List<Gasto> gastos = new ArrayList<>();
	
	public static AdaptadorGastosJSON getInstancia() {
		if(instancia==null) {
			instancia = new AdaptadorGastosJSON();
		} return instancia;
	}
	
	
	private AdaptadorGastosJSON() {
        // Aquí cargarías los datos del fichero JSON al iniciar
        // cargarGastosDesdeJSON();
    }

	@Override
	public void add(Gasto gasto) {
		gastos.add(gasto);
		
	}

	@Override
	public void remove(Gasto gasto) {
		gastos.remove(gastos);
		
	}

	@Override
	public void update(Gasto entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Gasto> getAll() {
		return Collections.unmodifiableList(gastos);
	}


	@Override
	public void recargarDatos() {
		// TODO Auto-generated method stub
		
	}

}
