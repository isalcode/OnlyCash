package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;

public class ComandoRmGasto implements IComando{

	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	
	@Override
	public String ejecutar(String[] args) {
		
		if(args.length!=2) {
			return "USO: rmgasto [ID]";
		}
		try {
		int id = Integer.parseInt(args[1]);
		List<Gasto> gastos = controlador.getGastos();
		if(gastos.stream()
				.anyMatch(g->g.getId()==id)) {
			controlador.borrarGasto(id);
			return "Gasto eliminado con éxito";
		} else  return "No se ha encontrado el gasto con id " + id ;
		} catch (NumberFormatException e) {
			return "Error: '" + args[1] + "' no es un ID válido. Debe ser un número entero.";
		}catch (Exception e) {
			return "Error inesperado al borrar: " + e.getMessage();}
	}
}
	
