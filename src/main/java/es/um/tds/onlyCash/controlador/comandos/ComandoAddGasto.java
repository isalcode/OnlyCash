package es.um.tds.onlyCash.controlador.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.limites.ILimite;
import javafx.scene.control.Alert;

public class ComandoAddGasto implements IComando {
    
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
            
            String cat = args[2];
            String descripcion = args[3];
            

            
            if(controlador.getCategoria(cat)==null) {
            	return "La categoria " + cat + " no existe";
            }
            
            
            LocalDate fecha;
            
            if (args.length == 5) {
                String fechaString = args[4];
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                fecha = LocalDate.parse(fechaString, formatter);
            } else {
                fecha = LocalDate.now();
            }

            List<ILimite> limitesSuperados = controlador.addGasto(descripcion, cat, cantidad, fecha);
            
            StringBuilder respuesta = new StringBuilder();
            
            respuesta.append("Gasto añadido correctamente:\n")
                     .append(" - Importe: ").append(cantidad).append("€\n")
                     .append(" - Descripción: ").append(descripcion).append("\n")
                     .append(" - Categoría: ").append(cat).append("\n")
                     .append(" - Fecha: ").append(fecha.toString()).append("\n");
            
            if(!limitesSuperados.isEmpty()) {
            	respuesta.append("\n LÍMITES SUPERADOS \n");
                for(ILimite limite : limitesSuperados) {
                    respuesta.append(" -> ").append(limite.getTextoNotificacion()).append("\n");
                }
            }

            return respuesta.toString();

        } catch (NumberFormatException e) {
            return "Error: La cantidad '" + args[1] + "' no es válida.";
        } catch (DateTimeParseException e) {
            return "Error: Formato de fecha inválido. Usa dd/MM/yyyy (ej: 31/12/2023)";
        } catch (Exception e) {
            return "Error inesperado: " + e.getMessage();
        }
    }
}