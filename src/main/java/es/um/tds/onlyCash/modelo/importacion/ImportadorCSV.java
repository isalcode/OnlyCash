package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.RepositorioCategorias;

public class ImportadorCSV implements IImportador {
	
	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("M/d/yyyy H:m");

	@Override
	public List<Gasto> importarGastos(File fichero) {
		
		List<Gasto> gastosImportados = new LinkedList<>();
		RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
		
		try {
			List<String> lineas = Files.readAllLines(fichero.toPath());
			for(int i=1; i<lineas.size(); i++) {
				String linea = lineas.get(i);
				if(linea.trim().isEmpty()) continue;
				
				String[] campos = linea.split(",");
				
				if(campos.length < 7) continue;
				
				String fechaStr = campos[0].trim();
                String account = campos[1].trim();
                String metodoPago = campos[2].trim();
                String nombreCategoria = campos[3].trim(); // Esta es la importante
                String nota = campos[4].trim();
                String payer = campos[5].trim();
                String cantidadStr = campos[6].trim();
                
                if(!payer.equalsIgnoreCase("Me")) {
                	continue;
                }
                
                LocalDate fecha;
                try {
                    fecha = LocalDate.parse(fechaStr, FORMATO_FECHA);
                } catch (DateTimeParseException e) {
                    System.err.println("Error fecha línea " + i);
                    continue; 
                }
                
                Categoria categoria = repoCategorias.getCategoria(nombreCategoria);
                
                if (categoria == null) {
                    continue; 
                }
                
                String descripcion = nota + " (" + metodoPago + ")";
                if (!account.equalsIgnoreCase("Personal")) {
                    descripcion += " [" + account + "]";
                }

                // 5. CANTIDAD
                double cantidad;
                try {
                    cantidad = Double.parseDouble(cantidadStr);
                } catch (NumberFormatException e) {
                    continue;
                }

                // 6. AÑADIR A LA LISTA
                Gasto nuevoGasto = new Gasto(descripcion, categoria, cantidad, fecha);
                gastosImportados.add(nuevoGasto);
                
                
			}
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		return gastosImportados;
	}

}
