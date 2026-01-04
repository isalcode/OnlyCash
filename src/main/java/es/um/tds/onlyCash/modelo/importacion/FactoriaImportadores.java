package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;

import es.um.tds.onlyCash.modelo.RepositorioGastos;

public class FactoriaImportadores {
	
	private static FactoriaImportadores instancia;
	
	public static FactoriaImportadores getInstancia() {
		if(instancia==null) {
			instancia = new FactoriaImportadores();
		} return instancia;
	}
	
	private FactoriaImportadores(){}
	
	public IImportador crearImportador(File fichero) {
		String nombre = fichero.getName().toLowerCase();
		
		if(nombre.endsWith(".csv")) {
			return new ImportadorCSV();
		}
		
		return null;
	}

}
