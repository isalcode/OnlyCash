package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;
import es.um.tds.onlyCash.modelo.limites.Limite;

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
            

            String tipoStr = l.getTipo().toString();
            String periodo = tipoStr.contains("MENSUAL") ? "Mensual" : "Semanal";
            
            String alcance;
            if (l.getCategoria() != null) {
                alcance = l.getCategoria().getTipo();
            } else {
                alcance = "General (Todo)";
            }
            

            String estado;
            if (l.getSuperado()) {
                estado = "SUPERADO";
            } else {
                estado = "OK";
            }
            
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
