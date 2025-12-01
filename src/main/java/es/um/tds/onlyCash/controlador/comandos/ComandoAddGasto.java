package es.um.tds.onlyCash.controlador.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import es.um.tds.onlyCash.controlador.ControladorDeModelo;

public class ComandoAddGasto implements IComando {
    
    // Instancia del modelo (Singleton)
    ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

    @Override
    public String ejecutar(String[] args) {
        // Aceptamos 4 parámetros (sin fecha) O 5 parámetros (con fecha)
        // args[0] es el nombre del comando "addgasto"
        if (args.length < 4 || args.length > 5) {
            return "USO: addgasto [Cantidad] [Categoria] [Descripción] (Opcional: [dd/MM/yyyy])";
        }

        try {
            String cantidadString = args[1].replace(',', '.');
            double cantidad = Double.parseDouble(cantidadString);
            
            String categoria = args[2];
            String descripcion = args[3];
            
            if(!controlador.getNombreCategorias().contains(categoria)) {
            	return "La categoria "+ categoria + " no existe, usa el comando addcategoria para crear una nueva categoría";
            }
            
            LocalDate fecha;
            
            if (args.length == 5) {
                String fechaString = args[4];
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                fecha = LocalDate.parse(fechaString, formatter);
            } else {
                fecha = LocalDate.now();
            }

            controlador.addGasto(descripcion, categoria, cantidad, fecha);

            return "✔ Gasto añadido correctamente:\n" +
                   "  - Importe: " + cantidad + "€\n" +
                   "  - Descripción: " + descripcion + "\n" +
                   "  - Categoría: " + categoria + "\n" +
                   "  - Fecha: " + fecha.toString(); // Muestra YYYY-MM-DD por defecto

        } catch (NumberFormatException e) {
            return "Error: La cantidad '" + args[1] + "' no es válida.";
        } catch (DateTimeParseException e) {
            return "Error: Formato de fecha inválido. Usa dd/MM/yyyy (ej: 31/12/2023)";
        } catch (Exception e) {
            return "Error inesperado: " + e.getMessage();
        }
    }
}