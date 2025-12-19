package es.um.tds.onlyCash.controlador.comandos;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoAddCategoria implements IComando{

	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	
	@Override
	public String ejecutar(String[] args) {
		if(args.length!=2) {
			return "USO: addcategoria [Nombre]";
		}
		String categoria = args[1];
		
		if(controlador.getCategoria(categoria)!=null) {
			return "La categoria " + categoria + " ya existe"; 
		}
		
		controlador.addNuevaCategoria(categoria);
		
		
		
		return "Categoria creada correctamente";
	}

}
