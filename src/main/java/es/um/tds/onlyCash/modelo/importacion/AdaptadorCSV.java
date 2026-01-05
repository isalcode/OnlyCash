package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.repositorios.RepositorioCategorias;

public class AdaptadorCSV implements IImportador{


	private LectorCSV lector;
	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("M/d/yyyy H:m");
	
	public AdaptadorCSV() {
        this.lector = new LectorCSV();
    }
	
	

	public List<Gasto> importarGastos(File fichero){
		
		List<Gasto> gastosImportados = new LinkedList<>();
		RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
		
		List<String[]> datos = lector.leerFicheroCSV(fichero);
		
		for(int i=0; i<datos.size(); i++){
			String[] campos = datos.get(i);
			if(campos.length<7) continue;
			
			String fechaStr = campos[0].trim();
            String account = campos[1].trim();
            String metodoPago = campos[2].trim();    
            String nombreCategoria = campos[3].trim();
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
                continue; 
            }
            
            Categoria categoria = repoCategorias.getCategoria(nombreCategoria);
            
            if(categoria==null) continue;
            
            String descripcion = nota + " (" + metodoPago + ")";
            if (!account.equalsIgnoreCase("Personal")) {
                descripcion += " [" + account + "]";
            }
            
            double cantidad;
            try {
                cantidad = Double.parseDouble(cantidadStr);
            } catch (NumberFormatException e) {
                continue;
            }
            
            Gasto nuevoGasto = new Gasto(descripcion, categoria, cantidad, fecha);
            gastosImportados.add(nuevoGasto);
            
		}
		
		
		return gastosImportados;
		
	}

}
