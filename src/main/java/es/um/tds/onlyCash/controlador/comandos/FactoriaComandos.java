package es.um.tds.onlyCash.controlador.comandos;

import java.util.HashMap;
import java.util.Map;

public class FactoriaComandos {
	private static final Map<String, IComando> comandos = new HashMap<>();
	
	static {
        comandos.put("ayuda", new ComandoAyuda());
        comandos.put("addgasto", new ComandoAddGasto());
        comandos.put("lsgastos", new ComandoListGastos());
        comandos.put("rmgasto", new ComandoRmGasto());
        comandos.put("editgasto", new ComandoEditGasto());
        comandos.put("addcategoria", new ComandoAddCategoria());
        comandos.put("lscategorias", new ComandoListCategorias());
        comandos.put("rmcategoria", new ComandoRmCategoria());
        comandos.put("addlimite", new ComandoAddLimite());
        comandos.put("lslimites", new ComandoListLimites());
        comandos.put("rmlimite", new ComandoRmLimite());
        comandos.put("import", new ComandoImportar());
        
    }

    public static IComando getComando(String nombre) {
        return comandos.get(nombre.toLowerCase());
    }

}
