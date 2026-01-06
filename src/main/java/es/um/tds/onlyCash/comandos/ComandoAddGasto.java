package es.um.tds.onlyCash.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.limites.ILimite;

public class ComandoAddGasto implements IComando {
    
    ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

    @Override
    public String ejecutar(String[] args) {
        //comprobación número de argumentos
        if (args.length < 4) {
            return "USO: addgasto [Cantidad] [Categoria] [Descripción] (Opcional: [dd/MM/yyyy])";
        }

        try {
            String cantidadString = args[1].replace(',', '.');
            double cantidad = Double.parseDouble(cantidadString);
            
            String cat = args[2];
         //descripción entrecomillada
            String descripcion;
            int indiceSiguienteArgumento;

            if (args[3].startsWith("\"")) {
                // Caso: Descripción entrecomillada
                StringBuilder sb = new StringBuilder();
                boolean comillaCierreEncontrada = false;
                int i = 3;

                for (; i < args.length; i++) {
                    sb.append(args[i]);
                    if (args[i].endsWith("\"")) {
                        comillaCierreEncontrada = true;
                        i++; 
                        break;
                    }
                    sb.append(" ");
                }

                if (!comillaCierreEncontrada) {
                    return "Error: La descripción comienza con comillas pero no se encontró la comilla de cierre.";
                }

                String rawDesc = sb.toString();
                // Protección por si el string es solo una comilla (ej. error de input)
                if (rawDesc.length() < 2) { 
                    return "Error: Formato de descripción incorrecto.";
                }
                
                // Quitamos las comillas del principio y del final
                descripcion = rawDesc.substring(1, rawDesc.length() - 1);
                indiceSiguienteArgumento = i;

            } else {
                descripcion = args[3];
                indiceSiguienteArgumento = 4;
            }

            // comprobar que la descripción no esté vacía
            if (descripcion == null || descripcion.trim().isEmpty()) {
                return "Error: La descripción del gasto no puede estar vacía.";
            }
            

            
            if(controlador.getCategoria(cat)==null) {
            	return "La categoria " + cat + " no existe";
            }
            
            
            LocalDate fecha;
            
            if (args.length == 5) {
                String fechaString = args[indiceSiguienteArgumento];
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