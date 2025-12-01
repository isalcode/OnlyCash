package es.um.tds.onlyCash.controlador.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoAddGasto implements IComando {
	
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

    @Override
    public String ejecutar(String[] args) {
        if (args.length != 4) {
            return "USO: addgasto [Cantidad] [Categoria] [Descripción] [Fecha en formato dd/MM/yyyy]";
        }

        try {
            String cantidadString = args[1].replace(',', '.');
            double cantidad = Double.parseDouble(cantidadString);
            String categoria = args[2];
            String descripcion = args[3];
            String fechaString = args[4]; 
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(fechaString, formatter);

            
            controlador.addGasto(descripcion, categoria, cantidad, fecha);

            return "✔ Gasto añadido correctamente:\n" +
		   "  - Importe: " + cantidad + "€\n" +
           "  - Descripción: " + descripcion + "\n" +
           "  - Categoría: " + categoria + "\n" +
           "  - Fecha: " + fecha + "\n";

        } catch (NumberFormatException e) {
            return "Error: Cantidad inválida.";
        } catch (DateTimeParseException e) {
            return "Error: Formato de fecha inválido. Usa dd/MM/yyyy (ej: 25/12/2023)";
        } catch (Exception e) {
            return "Error inesperado: " + e.getMessage();
        }
    }
}