package es.um.tds.onlyCash.controlador.comandos;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoAddGasto implements IComando {
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

    @Override
    public String ejecutar(String[] args) {
        if (args.length != 4) {
            return "USO: addgasto [Cantidad] [Categoria] [Descripción]";
        }

        try {
            String cantidadString = args[1].replace(',', '.');
            double cantidad = Double.parseDouble(cantidadString);
            String categoria = args[2];
            String descripcion = args[3];

            
            controlador.addGasto(descripcion, categoria, cantidad);

            return "✔ Gasto añadido correctamente:\n" +
		   "  - Importe: " + cantidad + "€\n" +
           "  - Descripción: " + descripcion + "\n" +
           "  - Categoría: " + categoria + "\n" ;

        } catch (NumberFormatException e) {
            return "Error: Cantidad inválida.";
        } catch (Exception e) {
            return "Error inesperado: " + e.getMessage();
        }
    }
}