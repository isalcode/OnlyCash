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
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class CuentasCompController {
	
	private ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	@FXML
    private void switchToHome() throws IOException {
		SetRoot.switchTo("home");
    }
	
	@FXML
    private void switchToEstadisticas() throws IOException {
		SetRoot.switchTo("estadisticas");
    }
	
	@FXML
    private void switchToConsola() throws IOException {
    	SetRoot.switchTo("consola");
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
	
	@FXML 
	private VBox contenedorCuentas; // Donde van las tarjetas de cuentas

    // --- FXML: CENTRO (Todo esto está oculto al principio) ---
    @FXML 
    private VBox panelCentral;      // El padre de todo el centro
    
    @FXML 
    private VBox contenedorMiembros;// Donde van las filas de saldos
    
    @FXML 
    private ChoiceBox<String> selectorPagador;
    
    @FXML 
    private TextField inputImporte;
    
    @FXML 
    private Button btnAnadirGasto;
    
    @FXML
    private Label errorAddGasto;
    
    @FXML 
    private Label tituloAddGasto;
    
    private CuentaCompartida cuentaActual = null;
   
	
	private Map<String, Double> participantesTemporales = new HashMap<>();
	
	public void initialize() {
		addPersonaBtn.setOnAction(e -> addPersona());
		crearCuentaBtn.setOnAction(e -> crearCuenta());
		panelCentral.setVisible(false);
		refrescarListaLateral();
	}
	
	// Método para tener un borrador en la creación de la cuenta compartida
    public void actualizarVistaPreviaCreacion() {
        panelCentral.setVisible(true);
        //sólo necesitamos la parte de la lista
        ocultarControlesGasto(true);

        contenedorMiembros.getChildren().clear();

        int totalPersonas = participantesTemporales.size();
        int conPorcentaje = 0;
        double sumaPorcentajes = 0;
        boolean hayNulos = false;

        for (Double p : participantesTemporales.values()) {
            if (p != null) {
                conPorcentaje++;
                sumaPorcentajes += p;
            } else {
                hayNulos = true;
            }
        }

        boolean esMixto = (conPorcentaje > 0 && hayNulos); 
        boolean esEquitativo = (conPorcentaje == 0 && totalPersonas > 0);
        
        //Cabecera lista temporal
        HBox header = new HBox();
        header.getStyleClass().add("cabeceraPersonasCuenta");
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new javafx.geometry.Insets(0, 0, 10, 0));
        header.getChildren().addAll(new Label("Personas añadidas"), crearSpacer(), new Label("Cuota"));
        contenedorMiembros.getChildren().add(header);

        
        //pintamos la lista de personas añadidas
        for (Map.Entry<String, Double> entry : participantesTemporales.entrySet()) {
            HBox fila = new HBox();
            fila.setAlignment(Pos.CENTER_LEFT);
            fila.setPadding(new javafx.geometry.Insets(5, 0, 5, 0));
            fila.getStyleClass().add("personasCuenta");
            
            Label lblNombre = new Label( entry.getKey());
            
            // Valor del porcentaje
            String textoPorcentaje;
            if (entry.getValue() == null) {
                textoPorcentaje = esEquitativo ? "Auto" : "Sin definir";
            } else {
                textoPorcentaje = entry.getValue() + "%";
            }
            
            Label lblValor = new Label(textoPorcentaje);
            lblValor.setPadding(new javafx.geometry.Insets(0, 5, 0, 0));
            
            //Botón para eliminar persona
            Button btnEliminar = new Button("Borrar");
            btnEliminar.getStyleClass().add("borrarBtn");
            btnEliminar.setOnAction(e -> {
                participantesTemporales.remove(entry.getKey());
                actualizarVistaPreviaCreacion(); // Recursividad para refrescar al borrar
            });

            fila.getChildren().addAll(lblNombre, crearSpacer(), lblValor, btnEliminar);
            contenedorMiembros.getChildren().add(fila);
        }

        //Resumen de porcentajes
        if (totalPersonas > 0) {
            HBox footer = new HBox();
            footer.setPadding(new javafx.geometry.Insets(15, 0, 0, 0));
            footer.setAlignment(Pos.CENTER_RIGHT);
            Label lblResumen = new Label();
            lblResumen.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

            if (esMixto) {
                lblResumen.setText("INVÁLIDO");
                lblResumen.setStyle("-fx-text-fill: #a21; -fx-font-weight: bold;");
            } else if (esEquitativo) {
                lblResumen.setText("Reparto a partes iguales ( " + 100/totalPersonas + "% ) por persona");
                lblResumen.setStyle("-fx-text-fill: #245;");
            } else {
                // Todos tienen porcentaje
                double restante = 100.0 - sumaPorcentajes;
                // Redondeamos para evitar el 0.0000001
                restante = Math.round(restante * 100.0) / 100.0;
                
                String color = (restante == 0) ? "#27ae60" : "#245"; // Verde si ya suman 100
                lblResumen.setText(String.format("Suma: %.2f%% | Restante: %.2f%%", sumaPorcentajes, restante));
                lblResumen.setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold;");
            }
            
            footer.getChildren().add(lblResumen);
            contenedorMiembros.getChildren().add(footer);
        }
    }

    // Método auxiliar para ocultar/mostrar lo de "Añadir Gasto"
    private void ocultarControlesGasto(boolean ocultar) {
        selectorPagador.setVisible(!ocultar);
        selectorPagador.setManaged(!ocultar); // setManaged false hace que no ocupe espacio visual
        
        inputImporte.setVisible(!ocultar);
        inputImporte.setManaged(!ocultar);
        
        btnAnadirGasto.setVisible(!ocultar);
        btnAnadirGasto.setManaged(!ocultar);
        
        errorAddGasto.setVisible(!ocultar);
        errorAddGasto.setManaged(!ocultar);
        
        tituloAddGasto.setVisible(!ocultar);
        tituloAddGasto.setManaged(!ocultar);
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
		
		if (participantesTemporales.containsKey(persona)) {
	            errorCrearCuenta.setText("Esa persona ya está en la lista.");
	            return;
	    }

		participantesTemporales.put(personaCuenta.getText(), porcentajePer);
		personaCuenta.setText("");
	    porcentajePersona.setText("");
	    
       
       actualizarVistaPreviaCreacion();
		
		
	}
	
	public void crearCuenta(){
	    errorCrearCuenta.setText("");

	    int totalPersonas = participantesTemporales.size();
	    if (totalPersonas == 0) {
	        errorCrearCuenta.setText("Debes añadir al menos una persona.");
	        participantesTemporales.clear();
	        return;
	    }

	    int conPorcentaje = 0;
	    double sumaPorcentajes = 0;
	    
	    //System.out.println("Tamaño del mapa: " + participantesTemporales.size());
	    //System.out.println("Contenido del mapa: " + participantesTemporales);

	    // Contamos cuántos tienen porcentaje definido (no son null)
	    for (Double p : participantesTemporales.values()) {
	        if (p != null) {
	            conPorcentaje++;
	            sumaPorcentajes += p;
	        }
	    }
	    
	    //Validación de los porcentajes

	    if (conPorcentaje == 0) {
	        // CASO 1: NINGUNO tiene porcentaje definido. Reparto equitativo.
	        // Extraemos solo los nombres (las claves del mapa) a una lista.
	        List<String> listaNombres = new LinkedList<>(participantesTemporales.keySet());
	        // Usamos el constructor que hiciste para reparto equitativo
	        controlador.crearCuentaCompartida(listaNombres);

	    } else if (conPorcentaje == totalPersonas) {
	        // CASO 2: todos tienen porcentaje definido.
	        
	        // Validación extra: ¿Suman 100? (Usamos un pequeño margen por errores de punto flotante)
	        if (Math.abs(sumaPorcentajes - 100.0) > 0.001) {
	             errorCrearCuenta.setText("Error: Los porcentajes suman " + sumaPorcentajes + "%, deben sumar 100%.");
	             participantesTemporales.clear();
	             return;
	        }

	        // Como sabemos que no hay nulls, podemos pasar el mapa directamente.
	        controlador.crearCuentaCompartidaPorcentajes(participantesTemporales);

	    } else {
	        // CASO 3: algunos definen porcentaje pero otros no
	        errorCrearCuenta.setText("O defines el porcentaje para TODOS, o para NINGUNO.");
	        participantesTemporales.clear();
	        return; // Salimos sin crear la cuenta
	    }


	    // --- SI LLEGAMOS AQUÍ, LA CUENTA SE HA CREADO CON ÉXITO ---
	    Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Cuenta añadida");
        alert.setContentText("Cuenta creada con éxito.");
        alert.setHeaderText(null);
        alert.show();
        
        refrescarListaLateral();
	    
	    // Limpieza final del formulario
	    participantesTemporales.clear();
	    //actualizarVisualizacionLista();
	    personaCuenta.setText("");
	    porcentajePersona.setText("");
	    
	    panelCentral.setVisible(false); 
        contenedorMiembros.getChildren().clear();
	    
	};
	
	
	
    private void refrescarListaLateral() {
        contenedorCuentas.getChildren().clear();
        List<CuentaCompartida> listaDeCuentas = controlador.getCuentasCompartidas();

        for (CuentaCompartida c : listaDeCuentas) {
            // HBox contenedor de la fila
            HBox fila = new HBox();
            fila.getStyleClass().add("cuentas"); // Tu clase CSS
            fila.setAlignment(Pos.CENTER_LEFT);
            fila.setPadding(new javafx.geometry.Insets(5, 5, 5, 10));

            // Nombre de la cuenta
            Label nombre = new Label("Cuenta " + controlador.getIdCuenta(c));
            // Si quieres poner estilo al label
            // nombre.setStyle("-fx-font-weight: bold;");

            // Botón Abrir
            Button btnAbrir = new Button("Abrir");
            btnAbrir.getStyleClass().add("abrirButton");
            
            Button btnBorrar = new Button("Borrar");
            btnBorrar.getStyleClass().add("borrarBtn");
            
            
            
            //Cargamos el centro
            btnAbrir.setOnAction(e -> cargarCuentaEnPanelCentral(c));
            
          //Borramos la cuenta
            btnBorrar.setOnAction(e -> {
            	controlador.borrarCuentaComp(controlador.getIdCuenta(c));
            	refrescarListaLateral();
            });
            

            // Estructura: Label - Espacio - Botón
            fila.getChildren().addAll(nombre, crearSpacer(), btnAbrir, btnBorrar);
            
            
           
            
            contenedorCuentas.getChildren().add(fila);
        }
    }
    
    private Region crearSpacer() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return spacer;
    }

    /**
     * Muestra la cuenta seleccionada en el centro y rellena los inputs
     */
    private void cargarCuentaEnPanelCentral(CuentaCompartida cuenta) {
        this.cuentaActual = cuenta;
        
        // 1. Hacemos visible el panel
        panelCentral.setVisible(true);
        
        // 2. Rellenamos la tabla de saldos
        actualizarTablaSaldos();

        // 3. Rellenamos el ChoiceBox con los participantes
        selectorPagador.getItems().clear();
        selectorPagador.getItems().addAll(cuenta.getSaldos().keySet());
        selectorPagador.getSelectionModel().selectFirst();
        btnAnadirGasto.setOnAction(e -> accionAnadirGasto());
        
        inputImporte.setText("");
        
        ocultarControlesGasto(false); 

    }
    
    private void accionAnadirGasto() {
        if (cuentaActual == null) return;
        errorAddGasto.setText("");
        
        String pagador = selectorPagador.getValue();
        String importeStr = inputImporte.getText();

        if (pagador == null || importeStr.isEmpty()) {
        	errorAddGasto.setText("Campo vacío");
            return; 
        }

        try {
            double importe = Double.parseDouble(importeStr);
            if(importe <= 0) {
            	errorAddGasto.setText("Importe no válido");
            	return;
            }
            
            // 1. Llamar a tu modelo
            controlador.addGastoCuentaCompartida(cuentaActual.getId(), pagador, importe);
            
            // 2. IMPORTANTE: Refrescar la tabla para ver los nuevos saldos
            actualizarTablaSaldos();
            
            // 3. Limpiar input
            inputImporte.setText("");
            
        } catch (NumberFormatException e) {
        	errorAddGasto.setText("Importe no válido");
        }
    }

    private void actualizarTablaSaldos() {
        contenedorMiembros.getChildren().clear();

        // --- CABECERA ---
        HBox header = new HBox();
        header.getStyleClass().add("personasCuenta");
        header.setAlignment(Pos.CENTER_LEFT);
        header.getChildren().addAll(new Label("Nombre"), crearSpacer(), new Label("Saldo"));
        header.getStyleClass().add("cabeceraPersonasCuenta");
        contenedorMiembros.getChildren().add(header);

        // --- FILAS DE PERSONAS ---
        for (Map.Entry<String, Double> entry : cuentaActual.getSaldos().entrySet()) {
            HBox fila = new HBox();
            fila.getStyleClass().add("personasCuenta"); // Reutilizo estilo para márgenes
            fila.setAlignment(Pos.CENTER_LEFT);
            fila.setPadding(new javafx.geometry.Insets(10, 0, 0, 0));

            Label lblNombre = new Label(entry.getKey());
            
            // Formato de dinero: 2 decimales y €
            double dinero = entry.getValue();
            Label lblSaldo = new Label(String.format("%.2f €", dinero));
            
            // Color condicional
            if (dinero < 0) lblSaldo.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;"); // Rojo
            else if (dinero > 0) lblSaldo.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;"); // Verde
            else lblSaldo.setStyle("-fx-font-weight: bold;");

            // Añadimos: Nombre - Spacer - Saldo
            fila.getChildren().addAll(lblNombre, crearSpacer(), lblSaldo);
            
            contenedorMiembros.getChildren().add(fila);
        }
    }
	
	
	
}
