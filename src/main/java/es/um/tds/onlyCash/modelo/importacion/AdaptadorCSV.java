package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.persistencia.RepositorioCategorias;

public class AdaptadorCSV implements IImportador{


	private LectorCSV lector;
	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("M/d/yyyy H:m");
	
	public AdaptadorCSV() {
        this.lector = new LectorCSV();
    }
	
	

	public List<Gasto> importarGastos(File fichero){
		
		return lector.leerFicheroCSV(fichero);
		
	}

}
