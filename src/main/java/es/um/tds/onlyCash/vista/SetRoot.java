package es.um.tds.onlyCash.vista;

import java.io.IOException;

import es.um.tds.App;

public class SetRoot {
	
	public static void switchTo(String ventana) throws IOException {
        App.setRoot(ventana);
    }

}
