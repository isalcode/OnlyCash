package es.um.tds.onlyCash.modelo;

import java.util.*;

public class CuentaCompartida {
	
	private int id;
	private static int contador = 0;
	private Map<String, Double> saldos;
    private Map<String, Double> porcentajes;
    
    //constructor con porcentajes definidos
 // Constructor CON porcentajes definidos (Recibe un Map)
    public CuentaCompartida(Map<String, Double> personasXporcentajes) {
        this.id = contador++;
        this.porcentajes = new HashMap<>(personasXporcentajes);
        this.saldos = new HashMap<>();
        personasXporcentajes.keySet().stream()
                            .forEach(p -> saldos.put(p, 0.0));
    }
    
    //constructor sin porcentajes definidos
    public CuentaCompartida(List<String> personas) {
    	this.id = contador++;
    	this.porcentajes = new HashMap<>();
    	this.saldos = new HashMap<>();
    	personas.stream().forEach( p -> porcentajes.put(p, (double)100.0/personas.size()));
        personas.stream().forEach(p -> saldos.put(p, 0.0));
    }
    
    //Constructor vacio para jackson
    public CuentaCompartida() {
        this.saldos = new HashMap<>();
        this.porcentajes = new HashMap<>();
    }
    
    //añadir gasto a la cuenta y actualizar los saldos
    public void addGasto(String pagador, double importe) {
        saldos.keySet().stream().forEach(persona -> {
            double cuota = importe * (porcentajes.get(persona) / 100.0);
            double saldoActual = saldos.get(persona);
            double nuevoSaldo = persona.equals(pagador) 
                                ? saldoActual + (importe - cuota)  // Si pagó
                                : saldoActual - cuota;             // Si no pagó
            saldos.put(persona, nuevoSaldo);
        });
    }
    
    // Método auxiliar para ver el estado
    public void imprimirEstado() {
        System.out.println("--- Cuenta " + id + " ---");
        
        saldos.keySet().stream().forEach(p ->
        		System.out.printf("%s (Cuota %.0f%%): %.2f euros\n", p, porcentajes.get(p), saldos.get(p)));
    }
    
    //getters y setters
    
	public Map<String, Double> getSaldos() {
		return Collections.unmodifiableMap(saldos);
	}

	public void setSaldos(Map<String, Double> saldos) {
		this.saldos = saldos;
	}

	public Map<String, Double> getPorcentajes() {
		return Collections.unmodifiableMap(porcentajes);
	}

	public void setPorcentajes(Map<String, Double> porcentajes) {
		this.porcentajes = porcentajes;
	}

	public int getId() {
		return id;
	}
	
	public static void establecerContador(int ultimoId) {
		contador = ultimoId + 1;
	}

}
