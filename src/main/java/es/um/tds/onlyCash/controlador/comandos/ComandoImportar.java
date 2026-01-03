package es.um.tds.onlyCash.controlador.comandos;

import java.io.File;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;

public class ComandoImportar implements IComando{
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	@Override
	public String ejecutar(String[] args) {
		
		if (args.length < 2) {
            return "USO: import [Ruta completa del fichero]";
        }
		
		String rutaArchivo = args[1];
        File fichero = new File(rutaArchivo);
        
        if (!fichero.exists()) {
            return "Error: El fichero no existe en la ruta especificada: " + rutaArchivo;
        }
        if (!fichero.isFile()) {
            return "Error: La ruta especificada no es un archivo válido.";
        }
        
        
        try {
            List<ILimite> limitesSuperados = controlador.importarGastos(fichero);

            StringBuilder respuesta = new StringBuilder();
            
            respuesta.append("Proceso de importación finalizado.\n")
                     .append("Fichero procesado: ").append(fichero.getName()).append("\n");

            if (limitesSuperados != null && !limitesSuperados.isEmpty()) {
                respuesta.append("\nLÍMITES SUPERADOS \n");
                for (ILimite limite : limitesSuperados) {
                    respuesta.append(" -> ").append(limite.getTextoNotificacion()).append("\n");
                }
            } else {
                respuesta.append("No se han detectado nuevos límites superados.");
            }

            return respuesta.toString();

        } catch (Exception e) {
            e.printStackTrace(); 
            return "Error inesperado durante la importación: " + e.getMessage();
        }
	}

}
