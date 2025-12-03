package es.um.tds.onlyCash.modelo;

import java.util.*;

public class RepositorioCuentasCompartidas {
	
	private static List<CuentaCompartida> cuentasCompartidas = new LinkedList<>();
	
	public static void guardarCuenta(CuentaCompartida cuenta) {
        cuentasCompartidas.add(cuenta);
    }
	
	public static List<CuentaCompartida> getCuentasCompartidas() {
        return new LinkedList<>(cuentasCompartidas);
    }
	
	public static CuentaCompartida buscarCuentaPorId(int id) {
        return cuentasCompartidas.stream()
            .filter(c -> c.getId() == id)
            .findFirst()
            .orElse(null);
    }
	
	public static void addGastoCuentaComp(int id, String pagador, double cantidad) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
		cuenta.addGasto(pagador, cantidad);
	}
	
	public static void borrarCuentaComp(int id) {
		CuentaCompartida cuenta = buscarCuentaPorId(id);
		cuentasCompartidas.remove(cuenta);
	}
	
	public static int getIdCuenta(CuentaCompartida cuenta) {
		return cuentasCompartidas.stream().filter(c -> c.equals(cuenta)).map(c -> c.getId()).findFirst().orElse(null);
	}
}
