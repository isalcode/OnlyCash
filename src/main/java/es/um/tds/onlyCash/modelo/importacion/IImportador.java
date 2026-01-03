package es.um.tds.onlyCash.modelo.importacion;

import java.io.File;
import java.util.List;

import es.um.tds.onlyCash.modelo.Gasto;

public interface IImportador {
	List<Gasto> importarGastos(File fichero);

}
