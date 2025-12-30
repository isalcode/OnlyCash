package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;
import es.um.tds.onlyCash.persistencia.AdaptadorAlertasJSON;
import es.um.tds.onlyCash.persistencia.IAlertasRepositorio;

public class HistorialAlertas {
	
	private static HistorialAlertas instancia;
	private AdaptadorAlertasJSON repositorio;
	
	private HistorialAlertas() {
		repositorio = AdaptadorAlertasJSON.getInstancia();
	}
	
	//patrón Singleton
	public static HistorialAlertas getInstancia(){
	  		
	  		if(instancia==null) {
	  			instancia = new HistorialAlertas();
	  			
	  		}
	  		return instancia;
	  	}
	
	public List<ILimite> getAlertas(){
		return repositorio.getAll();
	}
	
	public void addAlerta(ILimite alerta) {
		repositorio.add(alerta);
	}
	
	
}
