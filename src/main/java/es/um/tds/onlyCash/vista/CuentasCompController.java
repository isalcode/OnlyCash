package es.um.tds.onlyCash.vista;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import es.um.tds.App;
import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.CuentaCompartida;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CuentasCompController {
	
	private ControladorDeModelo controlador = new ControladorDeModelo();

	@FXML
    private void switchToHome() throws IOException {
        App.setRoot("home");
    }
	
	@FXML
    private void switchToEstadisticas() throws IOException {
        App.setRoot("estadisticas");
    }
	
	@FXML
	private TextField personaCuenta;
	
	@FXML
	private TextField porcentajePersona;
	
	@FXML
	private Label errorCrearCuenta;
	
	@FXML
	private Button addPersonaBtn;
	
	@FXML
	private Button crearCuentaBtn;
	
	private Map<String, Double> participantesTemporales = new HashMap<>();
	
	public void initialize() {
		addPersonaBtn.setOnAction(e -> addPersona());
		crearCuentaBtn.setOnAction(e -> crearCuenta());
	}
	
	
	public void addPersona() {
		errorCrearCuenta.setText("");
		
		String persona = personaCuenta.getText().trim();
		String porcentaje = porcentajePersona.getText().trim();
		
		if(persona.isEmpty()) {
			errorCrearCuenta.setText("Debes rellenar el campo persona");
			return;
		}
		
		String porcentajeNormalizado = porcentaje.replace(",", ".");
		
		Double porcentajePer = null;
		if(!porcentaje.isEmpty()) {
	        try {
	            porcentajePer = Double.parseDouble(porcentajeNormalizado);
	        } catch (NumberFormatException e) {
	            errorCrearCuenta.setText("El porcentaje debe ser un número válido.");
	            personaCuenta.setText("");
	    	    porcentajePersona.setText("");
	            return;
	        }
	        
	        if(porcentajePer <= 0 || porcentajePer > 100) {
	        	errorCrearCuenta.setText("El porcentaje debe ser positivo y menor que 100");
	        	personaCuenta.setText("");
	    	    porcentajePersona.setText("");
	        	return;
	        }
		}

		participantesTemporales.put(personaCuenta.getText(), porcentajePer);
		personaCuenta.setText("");
	    porcentajePersona.setText("");
		
		
	}
	
	public void crearCuenta(){
	    errorCrearCuenta.setText("");

	    int totalPersonas = participantesTemporales.size();
	    if (totalPersonas == 0) {
	        errorCrearCuenta.setText("Error: Debes añadir al menos una persona.");
	        participantesTemporales.clear();
	        return;
	    }

	    int conPorcentaje = 0;
	    double sumaPorcentajes = 0;
	    
	    System.out.println("Tamaño del mapa: " + participantesTemporales.size());
	    System.out.println("Contenido del mapa: " + participantesTemporales);

	    // Contamos cuántos tienen porcentaje definido (no son null)
	    for (Double p : participantesTemporales.values()) {
	        if (p != null) {
	            conPorcentaje++;
	            sumaPorcentajes += p;
	        }
	    }


	    // --- LÓGICA DE VALIDACIÓN "TODOS O NINGUNO" ---

	    if (conPorcentaje == 0) {
	        // CASO 1: NINGUNO tiene porcentaje definido. Reparto equitativo.
	        // Extraemos solo los nombres (las claves del mapa) a una lista.
	        List<String> listaNombres = new LinkedList<>(participantesTemporales.keySet());
	        // Usamos el constructor que hiciste para reparto equitativo
	        controlador.crearCuentaCompartida(listaNombres);

	    } else if (conPorcentaje == totalPersonas) {
	        // CASO 2: TODOS tienen porcentaje definido. Reparto personalizado.
	        
	        // Validación extra: ¿Suman 100? (Usamos un pequeño margen por errores de punto flotante)
	        if (Math.abs(sumaPorcentajes - 100.0) > 0.001) {
	             errorCrearCuenta.setText("Error: Los porcentajes suman " + sumaPorcentajes + "%, deben sumar 100%.");
	             participantesTemporales.clear();
	             return;
	        }

	        // Como sabemos que no hay nulls, podemos pasar el mapa directamente.
	        controlador.crearCuentaCompartidaPorcentajes(participantesTemporales);

	    } else {
	        // CASO 3: MIXTO (Algunos sí, algunos no). ESTO ES UN ERROR.
	        errorCrearCuenta.setText("Error inconsistente: O defines el porcentaje para TODOS, o para NINGUNO.");
	        participantesTemporales.clear();
	        return; // Salimos sin crear la cuenta
	    }


	    // --- SI LLEGAMOS AQUÍ, LA CUENTA SE HA CREADO CON ÉXITO ---
	    Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Cuenta añadida");
        alert.setContentText("Cuenta creada con éxito.");
        alert.setHeaderText(null);
        alert.show();
	    
	    // Limpieza final del formulario
	    participantesTemporales.clear();
	    //actualizarVisualizacionLista();
	    personaCuenta.setText("");
	    porcentajePersona.setText("");
	    
	};
	
	
	
}
