package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoListCategorias implements IComando{
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();	

	@Override
	public String ejecutar(String[] args) {
		List<String> categorias = controlador.getNombreCategorias();
		
		if(categorias.isEmpty()) {
			return "No existe ninguna categoria";
		}
		
		StringBuilder sb = new StringBuilder();
        
        sb.append("CATEGORÍAS DISPONIBLES:\n");
        sb.append("-----------------------\n");

        for (String nombre : categorias) {
            sb.append(String.format("  > %s\n", nombre));
        }

        sb.append("\nTotal: " + categorias.size() + " categorías.");
        return sb.toString();
		
	}

}
