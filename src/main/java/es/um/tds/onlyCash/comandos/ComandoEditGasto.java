package es.um.tds.onlyCash.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.persistencia.RepositorioGastos;

public class ComandoEditGasto implements IComando {

    ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
    RepositorioGastos repositorio = RepositorioGastos.getInstancia();
    
    @Override
    public String ejecutar(String[] args) {
        
        // Mínimo 5 argumentos: cmd, id, cantidad, categoria, descripcion
        if(args.length < 5) {
            return "USO: editgasto [ID] [Cantidad] [Categoria] \"[Descripción]\" (Opcional: [dd/MM/yyyy])";
        }
        
        LocalDate fecha = null;
        
        try {
            // 1. Parseo de datos fijos
            int id = Integer.parseInt(args[1]);
            String cantidadString = args[2].replace(',', '.');
            double cantidad = Double.parseDouble(cantidadString);
            String cat = args[3];
            
            // 2. Verificación de existencia (lo hacemos antes para fallar rápido)
            if(repositorio.buscarGastoPorId(id) == null) {
                return "No existe ningún gasto con id " + id;
            }

            
            String desc;
            int indiceSiguienteArgumento; //para buscar la fecha
            
            
            if (args[4].startsWith("\"")) {
                StringBuilder sb = new StringBuilder();
                boolean comillaCierreEncontrada = false;
                int i = 4;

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
                if (rawDesc.length() < 2) { 
                    return "Error: Formato de descripción incorrecto.";
                }
                
                desc = rawDesc.substring(1, rawDesc.length() - 1);
                indiceSiguienteArgumento = i;

            } else {
                
                desc = args[4];
                indiceSiguienteArgumento = 5;
            }

            //descripción no vacía
            if (desc == null || desc.trim().isEmpty()) {
                return "Error: La descripción del gasto no puede estar vacía.";
            }
            
           
            if(indiceSiguienteArgumento < args.length) {
                String fechaString = args[indiceSiguienteArgumento];
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                fecha = LocalDate.parse(fechaString, formatter);
            } else {
                // Si no hay más argumentos, mantenemos la fecha original del gasto
                fecha = repositorio.buscarGastoPorId(id).getFecha();
            }
            
            //llamar al controlador para editar gasto
            controlador.editarGasto(id, desc, cat, cantidad, fecha);
            
            return "Gasto editado correctamente \n"
            + "ID: " + id + " Cantidad: " + cantidad + " Categoria: " + controlador.getCategoria(cat) + " Descripción: " + desc;
            
        } catch(NumberFormatException e) {
            return "Error: El ID o la cantidad deben ser números válidos.";
        } catch (DateTimeParseException e) {
            return "Error: Formato de fecha inválido (dd/MM/yyyy).";
        } catch (Exception e) {
            return "Error inesperado: " + e.getMessage();
        }
    }
}
