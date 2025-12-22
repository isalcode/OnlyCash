package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;

public class ComandoRmLimite implements IComando{
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	@Override
	public String ejecutar(String[] args) {
		
		if(args.length!=2) {
			return "USO: rmlimite [ID]";
		}
		
		
		int id = Integer.parseInt(args[1]);
		List<ILimite> limites = controlador.getLimites();
		if(limites.stream()
				.anyMatch(l->l.getId()==id)) {
			controlador.borrarLimite(id);
			return "Límite eliminado con éxito";
		} else  return "No se ha encontrado el límite con id " + id ;
		
	}

}
