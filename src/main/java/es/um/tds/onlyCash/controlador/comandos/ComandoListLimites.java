package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.*;

public class ComandoListLimites implements IComando{
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	@Override
	public String ejecutar(String[] args) {
		List<ILimite> limites = controlador.getLimites();
		
		
		if(limites.isEmpty()) return "No hay ningún límite condfigurado aún";
		
		StringBuilder sb = new StringBuilder();
        sb.append("LÍMITES CONFIGURADOS:\n");
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("%-4s | %-10s | %-10s | %s\n", "ID", "CANTIDAD", "PERIODO", "ALCANCE"));
        sb.append("--------------------------------------------------\n");
        
        for (ILimite l : limites) {
            

        	String periodo = null;
            String alcance = null;
           
            
            if (l instanceof LimiteMensual) {
                periodo = "Mensual";
                alcance = "General (Todo)";
            } 
            else if (l instanceof LimiteMensualCategoria) {
                periodo = "Mensual";
                alcance = ((LimiteMensualCategoria) l).getCategoria().getTipo();
            } 
            else if (l instanceof LimiteSemanal) {
                periodo = "Semanal";
                alcance = "General (Todo)";
            } 
            else if (l instanceof LimiteSemanalCategoria) {
                periodo = "Semanal";
                alcance = ((LimiteSemanalCategoria) l).getCategoria().getTipo();
            }
            

            String estado = l.getSuperado() ? "SUPERADO" : "OK";
            
            sb.append(String.format("%-4d | %-11.2f€ | %-10s | %-20s | %s\n", 
                    l.getId(), 
                    l.getCantidad(), 
                    periodo, 
                    alcance,
                    estado));
        }
        
        sb.append("----------------------------------------------------------------------\n");
        sb.append("Total: " + limites.size() + " límites registrados.");
        
        return sb.toString();
	}

}
