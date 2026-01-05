package es.um.tds.onlyCash.persistencia;

import java.util.*;


import com.fasterxml.jackson.core.type.TypeReference;

import es.um.tds.onlyCash.modelo.CuentaCompartida;
import es.um.tds.onlyCash.modelo.repositorios.ICuentasRepositorio;

public class RepositorioCuentasCompartidas implements ICuentasRepositorio{
	
	private static RepositorioCuentasCompartidas instancia;
	private List<CuentaCompartida> cuentas;
    private static final String RUTA_FICHERO = "cuentas.json";
    private ManejadorFicherosJSON manejador = ManejadorFicherosJSON.getInstancia();
	
	private RepositorioCuentasCompartidas() {
		this.cuentas = manejador.cargar(RUTA_FICHERO, new TypeReference<List<CuentaCompartida>>() {});
		if (!cuentas.isEmpty()) {
	        int maxId = cuentas.stream()
	                           .mapToInt(CuentaCompartida::getId)
	                           .max()
	                           .orElse(0);
	        
	        CuentaCompartida.establecerContador(maxId);
	    }
	}
	
	public static RepositorioCuentasCompartidas getInstancia() {
        if(instancia == null) {
            instancia = new RepositorioCuentasCompartidas();
        }
        return instancia;
    }
	
	@Override
	public void add(CuentaCompartida cuenta) {
        cuentas.add(cuenta);
        guardarCambios();
    }
	
	@Override
	public List<CuentaCompartida> getAll() {
       return Collections.unmodifiableList(cuentas);
    }
	
	@Override
	public CuentaCompartida buscarCuentaPorId(int id) {
        return cuentas.stream()
        		.filter(c -> c.getId() == id)
        		.findFirst()
                .orElse(null);
    }
	
	public void addGastoCuentaComp(int id, String pagador, double cantidad) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
        if (cuenta != null) {
            cuenta.addGasto(pagador, cantidad);
            
            guardarCambios();
        }
	}
	
	public void borrarCuentaComp(int id) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
        if(cuenta != null) {
            this.remove(cuenta);
            guardarCambios();
        }
	}
	
	public int getIdCuenta(CuentaCompartida cuenta) {
		return cuentas.stream().filter(c -> c.equals(cuenta)).map(c -> c.getId()).findFirst().orElse(null);
	}
	
	
	private void guardarCambios() {
        manejador.guardar(RUTA_FICHERO, cuentas);
    }

	@Override
	public void remove(CuentaCompartida cuenta) {
		cuentas.remove(cuenta);
		guardarCambios();
		
	}

	

	
}
