package es.um.tds.onlyCash.controlador.comandos;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoRmCategoria implements IComando{

	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	
	@Override
	public String ejecutar(String[] args) {
		
		if(args.length!=2) {
			return "USO: rmcategoria [Categoria]";
		}
		
		String categoria =args[1];
		
		if(controlador.getCategoria(categoria)==null) {
			return "La categoría " + categoria +" no existe";
		}
		
		if(controlador.borrarCategoria(controlador.getCategoria(categoria))) {
			return "Categoría " + categoria + " eliminada con éxito";
		}else return "La categoría " + categoria + " no puede ser borrada porque tiene gastos asociados";
	}

}
