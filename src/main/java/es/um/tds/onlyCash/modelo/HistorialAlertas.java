package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;

public class HistorialAlertas {
	
	private static HistorialAlertas instancia;
	private List<ILimite> alertas;
	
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
	
	public List<ILimite> getAlertas(){
		return Collections.unmodifiableList(alertas);
	}
	
	public void addAlerta(ILimite alerta) {
		alertas.add(alerta);
	}
	
	
}
