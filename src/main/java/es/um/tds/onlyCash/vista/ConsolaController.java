package es.um.tds.onlyCash.vista;

import java.io.IOException;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class ConsolaController {
	
		private ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	
		
		private final String prompt = "onlyCash@App:";
		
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
	    public void initialize(){
	    	inicializarTerminal();
	    	
	    	textoConsola.setOnKeyPressed(this::procesarEventoTeclado);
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
	            event.consume(); // IMPORTANTE: Evita el salto de línea estándar de JavaFX
	            manejarComando();
	        } 
	        
	        // 2. Detecta si  BORRAR 
	        else if (event.getCode() == KeyCode.BACK_SPACE) {
	            // No se puede borrar el prompt
	            if (textoConsola.getCaretPosition() <= limiteEditable) {
	                event.consume();
	            }
	        }
	    	
	        else if (event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.UP) {
	            if (textoConsola.getCaretPosition() <= limiteEditable) {
	                event.consume();
	            }
	        }
	    }
	    
	    private void manejarComando() {
	    	String textoTotal = textoConsola.getText();
	    	
	    	if (textoTotal.length() < limiteEditable) {
	             textoTotal = prompt; // Recuperación defensiva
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
	    	String comando = partes[0].toLowerCase();
	    	
	    	switch(comando) {
	    	case "ayuda": 
	    		return "Comandos disponibles:\n" +
	    			"addgasto [Cantidad] [Categoria] [Descripción] -> Añadir un gasto.\n " +
	    			"clear -> Limpia la pantalla.";
	    			
	    	case "addgasto":
	    		if(partes.length==4) {
	    			return procesarAddGasto(partes);
	    		} else return "Uso: addgasto [Cantidad] [Categoria] [Descripción]";
	    	
	    	case "clear":
	    		textoConsola.setText("");
	    		return "";
	    	
	    	default:
	    		return "Comando '" + comando +"' no encontrado. Escriba 'ayuda' para ver los comando disponibles.";
	    	}
	    }
	    
	    private String procesarAddGasto(String[] partes) {
	    	try {
	    		
	    		String cantidadString = partes[1].replace(',', '.');
	    		double cantidad = Double.parseDouble(cantidadString);
	    		
	    		String categoria = partes[2];
	    		String descripcion = partes[3];
	    		
	    		controlador.addGasto(descripcion, categoria, cantidad);
	    		
	    		return "✔ Gasto añadido correctamente:\n" +
	    			"	- Importe: " + cantidad + "€\n" +
	               "  - Descripción: " + descripcion + "\n" +
	               "  - Categoría: " + categoria + "\n" ;
	    		
	    	
	    	} catch (NumberFormatException e) {
	            return "Error: '" + partes[1] + "' no es una cantidad válida (use formato 10.50).";
	        } catch (Exception e) {
	            // Captura cualquier otro error (ej. base de datos, lógica del modelo)
	            return "Error inesperado al guardar el gasto: " + e.getMessage();
	        }
	    }
	    
	    

}
