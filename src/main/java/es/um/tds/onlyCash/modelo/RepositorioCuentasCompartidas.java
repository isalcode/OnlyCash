package es.um.tds.onlyCash.modelo;

import java.util.*;

import es.um.tds.onlyCash.persistencia.AdaptadorCuentasJSON;
import es.um.tds.onlyCash.persistencia.AdaptadorGastosJSON;
import es.um.tds.onlyCash.persistencia.ICuentasRepositorio;

public class RepositorioCuentasCompartidas {
	
	private static RepositorioCuentasCompartidas instancia;
	private ICuentasRepositorio repositorio;
	
	private RepositorioCuentasCompartidas() {
		repositorio = AdaptadorCuentasJSON.getInstancia();
	}
	
	public static RepositorioCuentasCompartidas getInstancia() {
        if(instancia == null) {
            instancia = new RepositorioCuentasCompartidas();
        }
        return instancia;
    }
	
	
	public void guardarCuenta(CuentaCompartida cuenta) {
        repositorio.add(cuenta);
    }
	
	public List<CuentaCompartida> getCuentasCompartidas() {
       return repositorio.getAll();
    }
	
	public CuentaCompartida buscarCuentaPorId(int id) {
        return repositorio.bucarPorId(id);
    }
	
	public void addGastoCuentaComp(int id, String pagador, double cantidad) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
        if (cuenta != null) {
            cuenta.addGasto(pagador, cantidad);
            
            repositorio.update(cuenta);
        }
	}
	
	public void borrarCuentaComp(int id) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
        if(cuenta != null) {
            repositorio.remove(cuenta);
        }
	}
	
	public int getIdCuenta(CuentaCompartida cuenta) {
		return repositorio.getAll().stream().filter(c -> c.equals(cuenta)).map(c -> c.getId()).findFirst().orElse(null);
	}
}
