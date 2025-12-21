package es.um.tds.onlyCash.controlador.comandos;

import java.util.HashMap;
import java.util.Map;

public class FactoriaComandos {
	private static final Map<String, IComando> comandos = new HashMap<>();
	
	static {
        comandos.put("addgasto", new ComandoAddGasto());
        comandos.put("ayuda", new ComandoAyuda());
        comandos.put("lsgastos", new ComandoListGastos());
        comandos.put("addcategoria", new ComandoAddCategoria());
        comandos.put("lscategorias", new ComandoListCategorias());
        comandos.put("rmgasto", new ComandoRmGasto());
        comandos.put("rmcategoria", new ComandoRmCategoria());
        
    }

    public static IComando getComando(String nombre) {
        return comandos.get(nombre.toLowerCase());
    }

}
