package es.um.tds.onlyCash.modelo;

import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.Limite;

public class HistorialAlertas {
	
	private static HistorialAlertas instancia;
	private List<Limite> alertas;
	
	private HistorialAlertas() {
		alertas = new LinkedList<>();
	}
	
	//patrón Singleton
	public static HistorialAlertas getInstancia(){
	  		
	  		if(instancia==null) {
	  			instancia = new HistorialAlertas();
	  			
	  		}
	  		return instancia;
	  	}
	
	public List<Limite> getAlertas(){
		return new LinkedList<Limite>(alertas);
	}
	
	public void addAlerta(Limite alerta) {
		alertas.add(alerta);
	}
	
	
}
