package es.um.tds.onlyCash.vista;

import java.io.IOException;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

import es.um.tds.App;
import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;

import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

// --- Imports de Gráficos ---
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

// --- Imports de Control
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;

//// --- Imports de CalendarFX ---
//import com.calendarfx.view.MonthView;
//import com.calendarfx.view.DateControl;
//import javafx.util.Callback; // IMPORTANTE PARA LA FABRICA DE CELDAS


public class EstadisticasController {
	
	private ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	
	// --- NUEVO: Mapa para recordar qué color tiene asignado cada categoría ---
	private Map<String, String> mapaColores = new HashMap<>();
	
	@FXML
	private TableView<Gasto> tablaGastos;
	
	@FXML
	private TableColumn<Gasto, Integer> colId;
	
	@FXML
	private TableColumn<Gasto, String> colDesc;
	
	@FXML
	private TableColumn<Gasto, String> colCat;
	
	@FXML
	private TableColumn<Gasto, String> colFecha;
	
	@FXML
	private TableColumn<Gasto, Double> colCant;
	
	@FXML 
	private PieChart pieGastos;
	
	@FXML
	private BarChart<String, Number> graficoGastos;
	
	@FXML
	private CategoryAxis ejeX;
	
	@FXML
	private NumberAxis ejeY;
	
	@FXML 
	private  StackPane contenedorCalendario;
	
    @FXML
    private void switchToHome() throws IOException {
        SetRoot.switchTo("home");
    }
    
    @FXML
    private void switchToCuentasCompartidas() throws IOException {
        SetRoot.switchTo("cuentasComp");
    }
    
    @FXML
    private void switchToConsola() throws IOException {
    	SetRoot.switchTo("consola");
    }
    
    @FXML
    public void initialize() {
    	// Limpiamos el mapa de colores al iniciar para generar nuevos
    	mapaColores.clear();
    	
    	inicializarTabla();
    	// El orden no importa, pero al llamarlos secuencialmente compartirán el mapa
    	inicializarPie();
    	inicializarGrafico();
    	inicializarCalendario();
    }
    
    public void inicializarTabla() {
    	colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
    	colDesc.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescripcion()));
    	colCat.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria().getTipo()));
    	colFecha.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFecha().toString()));
    	colCant.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCantidad()));

    	List<Gasto> gastos = controlador.getGastos();
    	ObservableList<Gasto> gastosObservables = FXCollections.observableArrayList(gastos);
    	tablaGastos.setItems(gastosObservables);
    }
    
    public void inicializarPie(){
    	List<Gasto> gastos = controlador.getGastos();
    	Map<String, Double> sumaPorCategoria = new HashMap<>();
    	
    	for(Gasto g : gastos) {
    		String tipo = g.getCategoria().getTipo();
    		sumaPorCategoria.put(tipo, sumaPorCategoria.getOrDefault(tipo, 0.0)+g.getCantidad());
    	}
    	
    	ObservableList<PieChart.Data> datosPie = FXCollections.observableArrayList();
    	for (Map.Entry<String, Double> entrada : sumaPorCategoria.entrySet()) {
    	    datosPie.add(new PieChart.Data(entrada.getKey(), entrada.getValue()));
    	}
    	
    	pieGastos.setData(datosPie);
    	
    	// Lista auxiliar para mantener el orden en la leyenda
    	List<String> listaColoresOrdenada = new ArrayList<>();
    	
		for (PieChart.Data data : pieGastos.getData()) {
            // CAMBIO: En lugar de generarColorAleatorio(), pedimos el color consistente
            String categoria = data.getName();
            String color = obtenerColorParaCategoria(categoria);
            
            // Lo guardamos en la lista para usarlo luego en la leyenda
            listaColoresOrdenada.add(color);
            
            if (data.getNode() != null) {
                data.getNode().setStyle("-fx-pie-color: " + color + ";");
            }
        }
		
		Platform.runLater(() -> {
	        Node legend = pieGastos.lookup(".chart-legend");
	        if (legend != null && legend instanceof Parent) {
	            int i = 0;
	            for (Node item : ((Parent) legend).getChildrenUnmodifiable()) {
	                if (item instanceof Label) {
	                    Label label = (Label) item;
	                    if (label.getGraphic() != null) {
	                        if (i < listaColoresOrdenada.size()) {
	                            label.getGraphic().setStyle("-fx-background-color: " + listaColoresOrdenada.get(i) + ";");
	                            i++;
	                        }
	                    }
	                }
	            }
	        }
	        
	        // Nombres de categorías en negrita
			Set<Node> etiquetas = pieGastos.lookupAll(".chart-pie-label");
            for (Node etiqueta : etiquetas) {
                if (etiqueta instanceof Text) {
                    etiqueta.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
                }
            }
	    });
    	
    	// Mostrar porcentajes
    	for (PieChart.Data data : pieGastos.getData()) {
    	    double total = datosPie.stream().mapToDouble(PieChart.Data::getPieValue).sum();
    	    double porcentaje = (data.getPieValue() / total) * 100;
    	    data.nameProperty().bind(
    	        Bindings.concat(data.getName(), " (", String.format("%.1f%%", porcentaje), ")")
    	    );
    	}
    }
    
    public void inicializarGrafico() {
    	List<Gasto> gastos = controlador.getGastos();
    	Map<String, Double> sumaPorCategoria = new HashMap<>();
    	
    	for(Gasto g : gastos) {
    		String tipo = g.getCategoria().getTipo();
    		sumaPorCategoria.put(tipo, sumaPorCategoria.getOrDefault(tipo, 0.0)+g.getCantidad());
    	}
    	
    	XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Gastos por categoría");
        
        for (Map.Entry<String, Double> entrada : sumaPorCategoria.entrySet()) {
            serie.getData().add(new XYChart.Data<>(entrada.getKey(), entrada.getValue()));
        }
        
        graficoGastos.getData().clear();
        graficoGastos.getData().add(serie);
        
        ejeX.setCategories(FXCollections.observableArrayList(sumaPorCategoria.keySet()));
        
        // Nombres en negrita
        ejeX.setTickLabelFont(Font.font("System", FontWeight.BOLD, 12));
        
        for (XYChart.Data<String, Number> data : serie.getData()) {
            Node barra = data.getNode();
            
            if (barra != null) {
                // CAMBIO: Pedimos el color consistente basado en el nombre de la categoría (XValue)
                String categoria = data.getXValue(); 
                String color = obtenerColorParaCategoria(categoria);
                
                barra.setStyle("-fx-bar-fill: " + color + ";");
            }
        }	
        
        graficoGastos.setLegendVisible(false);
        
        double maxBarScale = 0.2; 
        graficoGastos.lookupAll(".chart-bar").forEach(barra -> barra.setScaleX(maxBarScale));
    }
    

    // Si la categoría ya tiene color, lo devuelve. Si no, crea uno nuevo y lo guarda.
    private String obtenerColorParaCategoria(String categoria) {
    	if (mapaColores.containsKey(categoria)) {
    		return mapaColores.get(categoria);
    	} else {
    		String nuevoColor = generarColorAleatorio();
    		mapaColores.put(categoria, nuevoColor);
    		return nuevoColor;
    	}
    }
    
    
    public void inicializarCalendario() {
        // 1. Preparar datos de gastos
        List<Gasto> gastos = controlador.getGastos();
        Map<LocalDate, Double> gastosPorDia = new HashMap<>();
        
        for (Gasto g : gastos) {
            LocalDate fecha = g.getFecha(); 
            if (fecha != null) {
                gastosPorDia.put(fecha, gastosPorDia.getOrDefault(fecha, 0.0) + g.getCantidad());
            }
        }
        // Gasto máximo para calcular intensidad del rojo
        double maxGasto = gastosPorDia.values().stream().mapToDouble(v -> v).max().orElse(1.0);

        // 2. Datos del Mes Actual
        YearMonth yearMonth = YearMonth.now();
        LocalDate primerDiaMes = yearMonth.atDay(1);
        int diasEnMes = yearMonth.lengthOfMonth();
        //Esto es para saber en que dia de la semana empieza el mes
        int diaSemanaInicio = primerDiaMes.getDayOfWeek().getValue() - 1; // 0=Lunes, 6=Domingo

        // 3. Crear cuadrícula (GridPane)
        GridPane grid = new GridPane();
        grid.setHgap(5); 
        grid.setVgap(5);
        grid.setAlignment(Pos.CENTER);

        // 4. Cabeceras (L M X J V S D)
        String[] diasSemana = {"L", "M", "X", "J", "V", "S", "D"};
        for (int i = 0; i < diasSemana.length; i++) {
            Label label = new Label(diasSemana[i]);
            label.setStyle("-fx-font-weight: bold; -fx-text-fill: #666;");
            StackPane celdaHeader = new StackPane(label);
            celdaHeader.setPrefSize(35, 20);
            grid.add(celdaHeader, i, 0);
        }

        // 5. Dibujar los días
        int columna = diaSemanaInicio;
        int fila = 1;

        for (int dia = 1; dia <= diasEnMes; dia++) {
            LocalDate fechaActual = yearMonth.atDay(dia);
            
            // Crear celda
            StackPane celda = new StackPane();
            celda.setPrefSize(35, 35);
            Label labelDia = new Label(String.valueOf(dia));
            celda.getChildren().add(labelDia);

            // --- LÓGICA DE COLOR (HEATMAP) ---
            Double gastoDia = gastosPorDia.get(fechaActual);
            
            if (gastoDia != null && gastoDia > 0) {
                double porcentaje = gastoDia / maxGasto;
                double opacidad = 0.2 + (porcentaje * 0.7); 
                String colorCss = String.format(Locale.US, "rgba(255, 0, 0, %.2f)", opacidad);
                
                celda.setStyle("-fx-background-color: " + colorCss + "; -fx-background-radius: 5px; -fx-cursor: hand;");
                if (opacidad > 0.5) labelDia.setTextFill(Color.WHITE);
                
                Tooltip.install(celda, new Tooltip("Gasto: " + String.format("%.2f€", gastoDia)));
            } else {
                celda.setStyle("-fx-background-color: #f4f4f4; -fx-background-radius: 5px;");
            }

            grid.add(celda, columna, fila);

            columna++;
            if (columna > 6) { columna = 0; fila++; }
        }

        // 6. Título del mes
        Label titulo = new Label(yearMonth.getMonth().toString() + " " + yearMonth.getYear());
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 0 0 10 0;");

        VBox layout = new VBox(10, titulo, grid);
        layout.setAlignment(Pos.CENTER);

        if (contenedorCalendario != null) {
            contenedorCalendario.getChildren().clear();
            contenedorCalendario.getChildren().add(layout);
        }
    }
    
    private String generarColorAleatorio() {
        int r = (int) (Math.random() * 155) + 100;
        int g = (int) (Math.random() * 155) + 100;
        int b = (int) (Math.random() * 155) + 100;
        return String.format("rgb(%d, %d, %d)", r, g, b);
    }
}