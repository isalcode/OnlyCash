package es.um.tds.onlyCash.controlador.comandos;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoAddLimite implements IComando{
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	@Override
	public String ejecutar(String[] args) {
		
		if(args.length<3 || args.length>4) {
			return "USO: addlimite [Cantidad] [Tipo] [Categoria(opcional)]";
		}
		
		try {
			String cantidadString = args[1].replace(',', '.');
			double cantidad = Double.parseDouble(cantidadString);
			String tipo = args[2].toLowerCase();
			String tipoNormalizado;
			
			if(tipo.equals("m")) {
				tipoNormalizado = "mensual";
			} else if (tipo.equals("s")){
				tipoNormalizado = "semanal";
			} else return "El tipo debe ser semanal(s) o mensual(m)";
			
			String nombreCategoria = null;
			
			if(args.length==4) {
				tipoNormalizado = tipoNormalizado+"categoria";
				String categoriaIn = args[3];
				nombreCategoria = controlador.getNombreCategorias().stream()
						.filter(c->c.equalsIgnoreCase(categoriaIn))
						.findFirst()
						.orElse(null);
				if(nombreCategoria==null) {
					return "La categoria "+ categoriaIn + " no existe";
				}
			}
			
			int idLimite = controlador.addLimite(cantidad, tipo, nombreCategoria);
			
			String infoCat = (nombreCategoria == null) ? "General" : nombreCategoria;
            return "Límite añadido (ID: " + idLimite + "): " + tipoNormalizado + " de " + cantidad + "€ [" + infoCat + "]";
		
		}
		catch (NumberFormatException e) {
			return "Error: La cantidad debe ser un número válido";
		} catch (Exception e) {
			return "Error insesperado: " +e.getMessage();
		}
	}

}
