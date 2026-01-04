package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;
import java.util.List;

import es.um.tds.onlyCash.modelo.Gasto;

public class AdaptadorCSV implements IImportador{

	private ImportadorCSV importador;
	
	public AdaptadorCSV(){
		this.importador = new ImportadorCSV();
	}
	
	@Override
	public List<Gasto> importarGastos(File fichero) {
		// TODO Auto-generated method stub
		return null;
	}

}
