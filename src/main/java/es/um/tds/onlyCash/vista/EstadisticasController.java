package es.um.tds.onlyCash.vista;

import java.io.IOException;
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
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class EstadisticasController {
	
	private ControladorDeModelo controlador = new ControladorDeModelo();
	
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
    private void switchToHome() throws IOException {
        App.setRoot("home");
    }
    
    @FXML
    private void switchToCuentasCompartidas() throws IOException {
        App.setRoot("cuentasComp");
    }
    
    @FXML
    public void initialize() {
    	// Limpiamos el mapa de colores al iniciar para generar nuevos
    	mapaColores.clear();
    	
    	inicializarTabla();
    	// El orden no importa, pero al llamarlos secuencialmente compartirán el mapa
    	inicializarPie();
    	inicializarGrafico();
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
    	
    	// Lista auxiliar SOLO para mantener el orden en la leyenda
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
    
    // --- NUEVO MÉTODO INTELIGENTE ---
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
    
    private String generarColorAleatorio() {
        int r = (int) (Math.random() * 155) + 100;
        int g = (int) (Math.random() * 155) + 100;
        int b = (int) (Math.random() * 155) + 100;
        return String.format("rgb(%d, %d, %d)", r, g, b);
    }
}