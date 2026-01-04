package es.um.tds.onlyCash.modelo;

import java.util.Collections;
import java.util.List;
import com.fasterxml.jackson.core.type.TypeReference;


import es.um.tds.onlyCash.modelo.limites.ILimite;
import es.um.tds.onlyCash.persistencia.IAlertasRepositorio;
import es.um.tds.onlyCash.persistencia.ManejadorFicherosJSON;

public class HistorialAlertas implements IAlertasRepositorio{
	
	private static HistorialAlertas instancia;
	private List<ILimite> alertas;
    private static final String RUTA_FICHERO = "alertas.json";
    private ManejadorFicherosJSON manejador = ManejadorFicherosJSON.getInstancia();
	
	private HistorialAlertas() {
		this.alertas = manejador.cargar(RUTA_FICHERO, new TypeReference<List<ILimite>>() {});
		
	}
	
	//patrón Singleton
	public static HistorialAlertas getInstancia(){
	  		
	  		if(instancia==null) {
	  			instancia = new HistorialAlertas();
	  			
	  		}
	  		return instancia;
	  	}
	
	
	@Override
	public List<ILimite> getAll(){
		return Collections.unmodifiableList(alertas);
	}
	
	@Override
	public void add(ILimite alerta) {
		alertas.add(alerta);
		guardarCambios();
	}
	


	@Override
	public void remove(ILimite alerta) {
		alertas.removeIf(a -> a.getId() == alerta.getId());
        guardarCambios();
	}
	
	private void guardarCambios() {
        manejador.guardar(RUTA_FICHERO, alertas);
    }
	
	
}
