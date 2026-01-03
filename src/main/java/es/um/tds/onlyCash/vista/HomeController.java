package es.um.tds.onlyCash.vista;

import javafx.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.limites.ILimite;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class HomeController {

	private ControladorDeModelo controlador = ControladorDeModelo.getInstancia();

	
	//Campos para definir un límite
	
    @FXML
    private ChoiceBox<String> cbTipoLimite;
    
    @FXML
    private Button addLimiteBtn;
    
    @FXML
    private TextField cantidadLimite;
    
    @FXML
    private Label errorLimite;
    
    @FXML
    private ChoiceBox<String> cbCategoria2;
    
    //Campos para mostrar límite guardado y borrar
    
    @FXML
    private VBox contenedorLimitesCreados;
    
    //contenedor para el historial de notificaciones
    
    @FXML
    private VBox contenedorHistorial;
    
    //campos para añadir gasto
    
    @FXML
    private TextField cantidadGasto;

    @FXML
    private TextArea descripcionGasto;

    @FXML
    private Label errorLabel;

    @FXML
    private ChoiceBox<String> cbCategoria1;
    
    @FXML
    private DatePicker fechaAddGasto;

    @FXML
    private Button anadirGastoBtn;
    
    @FXML
    private Button btnImportar;
    
    //campos para el filtrado
    
    @FXML
    private VBox VBoxResultados;
    
    @FXML
    private VBox VBoxCategorias;
    
    @FXML
    private VBox VBoxMeses;
    
    @FXML
    private Button filtrarBtn;
    
    @FXML
    private Label errorFiltrar;
    
    @FXML
    private DatePicker filtroFecha1;
    
    @FXML
    private DatePicker filtroFecha2;
    
    @FXML
    private Label numResultados;
    
    //creación de categorías
    
    @FXML
    private Button categoriaNuevaBtn;
    
    @FXML
    private TextField categoriaNuevaText;
    
    //eliminación de categorías
    @FXML
    private Button borrarCatBtn;
    
    //métodos de cambio de ventana

    @FXML
    private void switchToEstadisticas() throws IOException {
    	SetRoot.switchTo("estadisticas");
    }
    
    @FXML
    private void switchToCuentasCompartidas() throws IOException {
    	SetRoot.switchTo("cuentasComp");
    }
    

    @FXML
    private void switchToConsola() throws IOException {
    	SetRoot.switchTo("consola");
    }
    
    //inicialización

    
    @FXML
    public void initialize() {
        refrescarChoiceBoxes();
        refrescarLimitesGuardados();
        refrescarHistorialNotifs();
        refrescarPanelCategorias();
        //inicializamos a la fecha de hoy
        fechaAddGasto.setValue(LocalDate.now());
    }
    
    //método de inicialización para las choice boxes

    private void refrescarChoiceBoxes() {

        // ChoiceBox Categorías 
        //List<Categoria> categorias = RepositorioCategorias.getCategorias(); //cuando tengamos la persistencia
    	cbCategoria1.getItems().addAll(controlador.getNombreCategorias());
    	cbCategoria1.getSelectionModel().selectFirst(); // seleccionar la primera categoría
        //cbCategorias.getItems().addAll(categorias);
    	cbCategoria2.getItems().addAll(controlador.getNombreCategorias());
    	cbCategoria2.getItems().add("Sin categoría");
        cbCategoria2.getSelectionModel().selectFirst(); // seleccionar la primera categoría

        // Tipo de límite
        cbTipoLimite.getItems().addAll("Mensual", "Semanal");
        cbTipoLimite.getSelectionModel().selectFirst(); // seleccionar "Mensual" por defecto
    }
    
    
    //añadir una notificación al historial
    
    public void addHistorial(String texto) {
    	HBox fila = new HBox();
    	fila.getStyleClass().add("alerta");
    	
    	Label textoAlerta = new Label();
    	textoAlerta.setText(texto);
    	textoAlerta.setWrapText(true);
    	
    	fila.getChildren().add(textoAlerta);
    	
    	contenedorHistorial.getChildren().add(fila);
    }
    
    
    //método para añadir gasto
    
    @FXML
    public void manejadorAnadirGasto() {
        errorLabel.setText(""); 
        String cantidadTexto = cantidadGasto.getText().trim();
        String descripcionTexto = descripcionGasto.getText().trim();

        //Comprobación campos vacíos
        if (cantidadTexto.isEmpty() || descripcionTexto.isEmpty() || cbCategoria1.getValue() == null) {
            errorLabel.setText("Debes rellenar todos los campos.");
            return;
        }

        //Validar campos
        String cantidadNormalizada = cantidadTexto.replace(",", ".");
        double cantidad;
        try {
            cantidad = Double.parseDouble(cantidadNormalizada);
        } catch (NumberFormatException e) {
            errorLabel.setText("La cantidad debe ser un número válido.");
            return;
        }

        //Cantidad mayor que cero
        if (cantidad <= 0) {
            errorLabel.setText("La cantidad debe ser mayor que cero.");
            return;
        }
        
        String categoria = cbCategoria1.getValue();
        
        LocalDate fecha = fechaAddGasto.getValue();

        if (fecha == null) {
            errorLabel.setText("El campo fecha no es válido");
            return;
        }
        
        

        // Si todo está bien añadir gasto y guardarlo
        //System.out.println("Gasto válido: " + cantidad + " | " + descripcionTexto + " | " + categoria);
        List<ILimite> limitesSuperados = controlador.addGasto(descripcionTexto, categoria, cantidad, fecha);
        
        
        //Notificar que el gasto se ha añadido
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Gasto añadido");
        alert.setHeaderText(null);
        alert.setContentText("El gasto se ha añadido correctamente.");
        alert.show();

        // limpiar campos
        cantidadGasto.clear();
        descripcionGasto.clear();
        
        //comprobamos si se ha superado algún límite
        for(ILimite limite : limitesSuperados) {
	        	 Alert alertSuperado = new Alert(Alert.AlertType.WARNING);
	             alertSuperado.setTitle("Límite superado");
	             alertSuperado.setHeaderText(null);
	             alertSuperado.setContentText(controlador.getTextoLimiteNotificación(limite));
	             alertSuperado.show();
	             addHistorial(limite.getTextoNotificacion());
        }
    }
    
    @FXML
    public void manejadorImportarGastos(ActionEvent event) {
    	
    	FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar fichero de gastos");
        
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Archivos soportados", "*.csv"),
                new FileChooser.ExtensionFilter("Todos los archivos", "*.*")
            );
    	
        javafx.scene.Node source = (javafx.scene.Node) event.getSource();
        File fichero = fileChooser.showOpenDialog(source.getScene().getWindow());
        
    	if(fichero != null) {
    		
    		List<ILimite> nuevasAlertas = controlador.importarGastos(fichero);
        	
        	if(!nuevasAlertas.isEmpty()) {
        		for(ILimite alerta : nuevasAlertas) {
        			Alert alertSuperado = new Alert(Alert.AlertType.WARNING);
    	             alertSuperado.setTitle("Límite superado");
    	             alertSuperado.setHeaderText(null);
    	             alertSuperado.setContentText(controlador.getTextoLimiteNotificación(alerta));
    	             alertSuperado.show();
    	             addHistorial(alerta.getTextoNotificacion());
        		}
        	}
    		
    	}
    	
    }
    
    //método de inicialización del historial
    
    public void refrescarHistorialNotifs() {
    	List<ILimite> limitesSuperados = controlador.getAlertas();
        for(ILimite limite : limitesSuperados) {
             addHistorial(limite.getTextoNotificacion());
        }
    }
    
   //método para añadir límite
    
    public void manejadorAddLimite() {
    	
    	errorLimite.setText("");
    	String cantidadTexto = cantidadLimite.getText().trim();
    	
    	//Comprobación campos vacíos
        if (cantidadTexto.isEmpty()) {
            errorLimite.setText("Debes rellenar todos los campos.");
            return;
        }

        //Validar campos
        String cantidadNormalizada = cantidadTexto.replace(",", ".");
        double cantidad;
        try {
            cantidad = Double.parseDouble(cantidadNormalizada);
        } catch (NumberFormatException e) {
            errorLimite.setText("La cantidad debe ser un número válido.");
            return;
        }

        //Cantidad mayor que cero
        if (cantidad <= 0) {
            errorLimite.setText("La cantidad debe ser mayor que cero.");
            return;
        }
        
        String categoria = null;
        
        if(!cbCategoria2.getValue().equals("Sin categoría")) {
        	categoria = cbCategoria2.getValue();
        }
        
        
        String tipo = cbTipoLimite.getValue();
        
        int idLimite = controlador.addLimite(cantidad, tipo, categoria);
        
        HBox fila = new HBox();
    	fila.getStyleClass().add("limite");
    	
    	Label textoAlerta = new Label();
    	if(categoria == null) {
    		textoAlerta.setText("Límite " + tipo + " de " + cantidad + "€");
    	} else {
    		textoAlerta.setText("Límite " + tipo + " de " + cantidad + "€ ||" + categoria);
    	}
    	
    	textoAlerta.setWrapText(true);
    	
    	Button borrarLimite = new Button();
    	
    	borrarLimite.setText("Borrar");
    	
    	borrarLimite.getStyleClass().add("borrarBtn");
    	
    	borrarLimite.setOnAction(e -> {
    		controlador.borrarLimite(idLimite);
    		contenedorLimitesCreados.getChildren().remove(fila);
    	});
    	
    	fila.getChildren().addAll(textoAlerta, crearSpacer(), borrarLimite);
    	
    	
    	
        contenedorLimitesCreados.getChildren().add(fila);
        
        cantidadLimite.setText("");
    	
    	
    }
    
    public void refrescarPanelCategorias() {
        VBoxCategorias.getChildren().clear();
        List<String> categoriasActuales = controlador.getNombreCategorias();

        for (String nombre : categoriasActuales) {
            CheckBox cb = new CheckBox(nombre);
            cb.getStyleClass().add("checkbox");
            VBoxCategorias.getChildren().add(cb);
        }
    }
    
    public void refrescarLimitesGuardados() {
    	List<ILimite> limites = controlador.getLimites();
    	for(ILimite limite : limites) {
    		HBox fila = new HBox();
        	fila.getStyleClass().add("limite");
        	
        	Label textoAlerta = new Label();
        	textoAlerta.setText(controlador.getTextoLimiteGuardado(limite));
        	
        	textoAlerta.setWrapText(true);
        	
        	Button borrarLimite = new Button();
        	
        	borrarLimite.setText("Borrar");
        	
        	borrarLimite.getStyleClass().add("borrarBtn");
        	
        	borrarLimite.setOnAction(e -> {
        		controlador.borrarLimite(limite.getId());
        		contenedorLimitesCreados.getChildren().remove(fila);
        	});
        	
        	fila.getChildren().addAll(textoAlerta, crearSpacer(), borrarLimite);

            contenedorLimitesCreados.getChildren().add(fila);
            
            cantidadLimite.setText("");
    	}
    }
    
   //mostrar resultados del filtro

    public void mostrarResultados(List<Gasto> gastosFiltrados) {

        VBoxResultados.getChildren().clear(); // Limpia resultados anteriores

        for (Gasto g : gastosFiltrados) {

            // --- Contenedor principal ---
            HBox fila = new HBox();
            fila.setAlignment(Pos.CENTER_LEFT);
            fila.setSpacing(20);
            fila.getStyleClass().add("resultadoGasto");
            fila.setPadding(new Insets(10, 10, 10, 0));

            // --- GridPane con columnas ---
            GridPane grid = new GridPane();
            grid.setHgap(20);
            grid.setAlignment(Pos.CENTER_LEFT);
            HBox.setMargin(grid, new Insets(0, 0, 0, 10));

            // Columnas
            ColumnConstraints col1 = new ColumnConstraints(120); // fecha
            ColumnConstraints col2 = new ColumnConstraints(60);  // cantidad
            ColumnConstraints col3 = new ColumnConstraints();
            col3.setHgrow(Priority.ALWAYS); // categoría expansiva
            grid.getColumnConstraints().addAll(col1, col2, col3);

            // Labels
            Label fechaLabel = new Label(g.getFecha().toString());
            fechaLabel.setFont(Font.font(14));
            GridPane.setHgrow(fechaLabel, Priority.NEVER);

            Label cantidadLabel = new Label(String.valueOf(g.getCantidad()));
            cantidadLabel.setFont(Font.font(14));
            GridPane.setHgrow(cantidadLabel, Priority.NEVER);

            Label categoriaLabel = new Label(g.getCategoria().getTipo());
            categoriaLabel.setFont(Font.font(14));
            GridPane.setHgrow(categoriaLabel, Priority.ALWAYS);

            grid.add(fechaLabel, 0, 0);
            grid.add(cantidadLabel, 1, 0);
            grid.add(categoriaLabel, 2, 0);

            // --- Botones ---
            Button editarBtn = new Button("Editar");
            editarBtn.setFont(Font.font(14));
            editarBtn.getStyleClass().add("editBtn");
            editarBtn.setMinWidth(Region.USE_PREF_SIZE);

            Button borrarBtn = new Button("Borrar");
            borrarBtn.setFont(Font.font(14));
            borrarBtn.getStyleClass().add("borrarBtn");
            borrarBtn.setMinWidth(Region.USE_PREF_SIZE); 
            
            borrarBtn.setOnAction(e -> {
                // Eliminar el gasto de la lista original
                controlador.borrarGasto(g.getId());
                VBoxResultados.getChildren().remove(fila);
                int totalRestantes = VBoxResultados.getChildren().size();
                numResultados.setText(totalRestantes + " resultados");
            });
            
            editarBtn.setOnAction(e -> {
            	abrirVentanaEdicion(g);
            });

            // --- HBox para botones ---
            HBox botonesBox = new HBox(10);
            botonesBox.getChildren().addAll(editarBtn, borrarBtn);
            botonesBox.setAlignment(Pos.CENTER_LEFT);

            // --- Ajuste de expansión ---
            HBox.setHgrow(grid, Priority.ALWAYS);
            HBox.setHgrow(botonesBox, Priority.NEVER);

            // Añadir grid + botones a la fila
            fila.getChildren().addAll(grid, botonesBox);

            // Insertar en el VBox principal
            VBoxResultados.getChildren().add(fila);
        }
    }

    
    //método para ver el estado de Date Picker
    
    public String estadoDatePicker(DatePicker dp) {
        String texto = dp.getEditor().getText();
        StringConverter<LocalDate> converter = dp.getConverter();

        try {
            LocalDate fecha = converter.fromString(texto);

            if (fecha == null) return "vacio";
            return "valido";

        } catch (Exception e) {
            return "invalido";
        }
    }
    
   


    //método para filtrar gastos
    
    public void filtrarGastos() {
    	
    	errorFiltrar.setText("");
    	numResultados.setText("");
    	
    	List<String> listaCategorias = new LinkedList<>();
    	List<String> listaMeses = new LinkedList<>();
    	
    	//comprobación de que las fechas son válidas en formato
    	if(estadoDatePicker(filtroFecha1).equals("invalido") || estadoDatePicker(filtroFecha2).equals("invalido")){
    		errorFiltrar.setText("El formato de las fechas es inválido");
    		return;
    	}
    	
    	//sacamos la lista de categorías
    	for (Node n : VBoxCategorias.getChildren()) {
    	    if (n instanceof CheckBox) {
    	        CheckBox cb = (CheckBox) n;
    	        if (cb.isSelected()) {
    	        	
    	        	listaCategorias.add(cb.getText());
    	        	
    	            
    	        }
    	    }
    	}
    	
    	
    	//sacamos la lista de meses
    	for (Node n : VBoxMeses.getChildren()) {
    	    if (n instanceof CheckBox) {
    	        CheckBox cb = (CheckBox) n;
    	        if (cb.isSelected()) {
    	        	 switch (cb.getText()) {
	    	            case "Enero": listaMeses.add("JANUARY");
	    	            break;
	    	            case "Febrero": listaMeses.add("FEBRUARY");
	    	            break;
	    	            case "Marzo" : listaMeses.add("MARCH");
	    	            break;
	    	            case "Abril" : listaMeses.add("APRIL");
	    	            break;
	    	            case "Mayo" : listaMeses.add("MAY");
	    	            break;
	    	            case "Junio" : listaMeses.add("JUNE");
	    	            break;
	    	            case "Julio" : listaMeses.add("JULY");
	    	            break;
	    	            case "Agosto" : listaMeses.add("AUGUST");
	    	            break;
	    	            case "Septiembre" : listaMeses.add("SEPTEMBER");
	    	            break;
	    	            case "Octubre" : listaMeses.add("OCTOBER");
	    	            break;
	    	            case "Noviembre" : listaMeses.add("NOVEMBER");
	    	            break;
	    	            case "Diciembre" : listaMeses.add("DECEMBER");
	    	            break; // o puedes lanzar excepción
	    	        };
    	            
    	        }
    	    }
    	}
    	
    	List<Gasto> gastosFiltrados = new LinkedList<>();
    	
    	
    	if(listaMeses.isEmpty() && listaCategorias.isEmpty() 
    	        && estadoDatePicker(filtroFecha1).equals("vacio") 
    	        && estadoDatePicker(filtroFecha2).equals("vacio")) {

    	    mostrarResultados(controlador.getGastos());
    	    numResultados.setText(controlador.getGastos().size() + " resultados");
    	    return;

    	} else if(estadoDatePicker(filtroFecha1).equals("invalido") 
    	        || estadoDatePicker(filtroFecha2).equals("invalido")) {

    	    errorFiltrar.setText("El formato de las fechas es inválido");
    	    return;

    	} else if(filtroFecha1.getValue() == null && filtroFecha2.getValue() == null){

    	    gastosFiltrados = controlador.filtrarGastos(listaCategorias, listaMeses);

    	} else if((filtroFecha1.getValue() == null && filtroFecha2.getValue() != null) ||
    	          (filtroFecha1.getValue() != null && filtroFecha2.getValue() == null)) {

    	    errorFiltrar.setText("Debes rellenar ambas fechas para usar un intervalo");
    	    return;

    	} else if(filtroFecha1.getValue().isAfter(filtroFecha2.getValue())) {

    	    errorFiltrar.setText("El orden de las fechas está mal");
    	    return;

    	} else if(!listaMeses.isEmpty()) {

    	    errorFiltrar.setText("No se puede filtrar por meses e intervalos a la vez");
    	    return;

    	} else {

    	    gastosFiltrados = controlador.filtrarGastosIntervalo(listaCategorias, 
    	            filtroFecha1.getValue(), filtroFecha2.getValue());
    	}
    	
    	numResultados.setText(gastosFiltrados.size() + " resultados");

		mostrarResultados(gastosFiltrados);
    	
    }
    
   
    //Método para crear nueva categoría
    
    public void crearNuevaCategoria() {
    	errorLabel.setText("");
    	
    	String categoriaTexto = categoriaNuevaText.getText();
    	if(categoriaTexto.isEmpty()) {
    		errorLabel.setText("Rellena el campo nueva categoría");
    		return;
    	}
    	
    	//si la categoría no se ha podido añadir entonces no se añade el checkbox
    	if(!controlador.addNuevaCategoria(categoriaTexto)) {
    		categoriaNuevaText.clear();
    		return;
    	}
    	
    	cbCategoria1.getItems().add(categoriaTexto);
    	cbCategoria2.getItems().add(categoriaTexto);
    	
    	CheckBox nuevoCheckBox = new CheckBox(categoriaTexto);
    	nuevoCheckBox.getStyleClass().add("checkbox");
    	
        VBoxCategorias.getChildren().add(nuevoCheckBox);

        categoriaNuevaText.clear();
    	
    }
    
    //Método para eliminar una categoría
    public void borrarCategoria() {
    	errorLabel.setText("");
    	
    	String nombreCategoria = cbCategoria1.getValue();
    	Categoria categoria = controlador.getCategoria(nombreCategoria);
    	if(categoria != null) {
    		if(!controlador.borrarCategoria(categoria)) {
    			errorLabel.setText("La categoría tiene gastos asociados, no eliminable");
    		} else {
    			//eliminar categoría del filtro
    			VBoxCategorias.getChildren().removeIf(node -> 
    	        node instanceof CheckBox && ((CheckBox) node).getText().equals(nombreCategoria)
    				);
    			//eliminar categoría del choicebox
    			cbCategoria1.setValue(null);
    			cbCategoria1.getItems().remove(nombreCategoria);
    			//eliminar categoría del choicebox de límites
    			cbCategoria2.getItems().remove(nombreCategoria);
    		}
    	}
    }
    
    private Region crearSpacer() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return spacer;
    }
    
    //abrir ventana para editar gasto
    
    public void abrirVentanaEdicion(Gasto gastoSeleccionado) {	
        try {
        	FXMLLoader loader = new FXMLLoader(getClass().getResource("/es/um/tds/editarGasto.fxml"));
            Parent root = loader.load();

            // Obtenemos el controlador de la vista que acabamos de cargar
            EditarGastoController editGastoController = loader.getController();
            
            // Pasamos los datos y la referencia al padre ANTES de mostrar la ventana
            editGastoController.initData(gastoSeleccionado, this.controlador);

            // Mostramos la ventana
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL); // Bloquea la ventana anterior
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
        
        filtrarGastos();
    }
    
    
    
    
}
