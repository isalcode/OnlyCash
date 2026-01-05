package es.um.tds.onlyCash.vista;

import java.io.IOException;


import es.um.tds.onlyCash.controlador.comandos.FactoriaComandos;
import es.um.tds.onlyCash.controlador.comandos.IComando;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class ConsolaController {
	
		
		private final String prompt = "onlyCash@App: ";
		
		private int limiteEditable;
	
		
		@FXML
		private TextArea textoConsola;
		
		@FXML
	    private void switchToHome() throws IOException {
	        SetRoot.switchTo("home");
	    }
	    
	    @FXML
	    private void switchToEstadisticas() throws IOException {
	        SetRoot.switchTo("estadisticas");
	    }
	    
	    @FXML
	    private void switchToCuentasCompartidas() throws IOException {
	        SetRoot.switchTo("cuentasComp");
	    }
	    
	    @FXML
	    public void initialize() {
	        inicializarTerminal();


	        textoConsola.addEventFilter(KeyEvent.KEY_PRESSED, this::procesarEventoTeclado);
	        
	       
	        textoConsola.setOnMouseClicked(e -> {
	            if (textoConsola.getCaretPosition() < limiteEditable) {
	                // Solo dejamos el cursor ahí para copiar texto, 
	                // pero la lógica de teclado impedirá escribir.
	            }
	        });
	    }
	    
	    private void inicializarTerminal() {
	    	textoConsola.setText("");
	    	textoConsola.appendText("Escriba 'ayuda' para ver los comandos disponibles.\n\n");
	    	imprimirPrompt();
	    	textoConsola.requestFocus();
	    }
	    
	    private void imprimirPrompt() {
	    	textoConsola.appendText(prompt);				
	    	limiteEditable = textoConsola.getText().length();
	    	textoConsola.positionCaret(limiteEditable); //Cursor al final del prompt
	    }
	    
	    private void procesarEventoTeclado(KeyEvent event) {
	        if (event.getCode() == KeyCode.ENTER) {
	            event.consume();
	            manejarComando();
	            return;
	        }

	        
	        boolean enZonaProhibida = textoConsola.getCaretPosition() < limiteEditable 
	                               || textoConsola.getSelection().getStart() < limiteEditable;

	        if (enZonaProhibida) {
	            if (event.getCode() == KeyCode.BACK_SPACE) {
	                event.consume();
	            }
	            // Si intenta borrar bloquear
	            else if (event.getCode() == KeyCode.DELETE) {
	                event.consume();
	            }
	            // Si escribimos en el historial, poner cursor en el prompt
	            else if (esTeclaDeEscritura(event)) {
	                event.consume();
	                textoConsola.positionCaret(textoConsola.getText().length()); // Lo mandamos al presente
	            }
	        }
	        
	        if (event.getCode() == KeyCode.BACK_SPACE && textoConsola.getCaretPosition() == limiteEditable) {
	            // Si no hay selección, pero estamos justo en el borde, no dejar borrar el prompt
	            if (textoConsola.getSelection().getLength() == 0) {
	                event.consume();
	            }
	        }
	        

	        if (event.getCode() == KeyCode.UP && textoConsola.getCaretPosition() <= limiteEditable) {
	             event.consume();
	        }
	    }
	    
	    
	    
	    private void manejarComando() {
	    	String textoTotal = textoConsola.getText();
	    	
	    	if (textoTotal.length() < limiteEditable) {
	             textoTotal = prompt;
	        }
	    	
	    	String orden = textoTotal.substring(limiteEditable);
	    	String respuesta = ejecutarComando(orden);
	    	
	    	if (orden.trim().equalsIgnoreCase("clear")) {
	             imprimirPrompt();
	             return;
	        }
	    	
	    	textoConsola.appendText("\n"+respuesta+"\n");
	    	imprimirPrompt();
	    }
	    
	    
	    private String ejecutarComando(String orden) {
	    	if(orden.trim().isEmpty()) return "";
	    	
	    	String[] partes = orden.trim().split("\\s+");
	    	String nombreComando = partes[0].toLowerCase();
	    	
	    	if(nombreComando.equals("clear")) {
	    		textoConsola.setText("");
	    		return "";
	    	}
	    	
	    	IComando comando = FactoriaComandos.getComando(nombreComando);

	        if (comando != null) {
	            return comando.ejecutar(partes);
	        } else {
	            return "Comando '" + nombreComando + "' no reconocido. Escriba 'ayuda'.";
	        }
	    	
	    	
	    }   
	    
	    
	    //Metodo auxiliar
	    private boolean esTeclaDeEscritura(KeyEvent event) {
	        return !event.isControlDown() && !event.isAltDown() && !event.isMetaDown()
	                && event.getText().length() > 0 
	                && !event.getCode().isNavigationKey()
	                && event.getCode() != KeyCode.ENTER;
	    }

}
