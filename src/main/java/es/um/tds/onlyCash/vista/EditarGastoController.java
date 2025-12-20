package es.um.tds.onlyCash.vista;

import java.io.IOException;
import java.time.LocalDate;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.RepositorioCategorias;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditarGastoController {
	
	
	private ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	private Gasto gasto;
	
	
	
	@FXML
	private TextField cantidadEdit;
	
	@FXML
	private Label errorEditarGasto;
	
	@FXML
	private TextField descripcionEdit;
	
	@FXML
	private ChoiceBox<String> categoriaEdit;
	
	@FXML
	private DatePicker fechaEditGasto;
	
	@FXML
	private Button guardarBtn;
	
	@FXML
    public void initialize() {
		errorEditarGasto.setText("");
		categoriaEdit.getItems().addAll(controlador.getNombreCategorias());
		
		
		guardarBtn.setOnAction(e -> {
			
			String cantidad = cantidadEdit.getText().trim();
	        String descripcion = descripcionEdit.getText().trim();
			
			if (cantidad.isEmpty() || descripcion.isEmpty()) {
	            errorEditarGasto.setText("Debes rellenar todos los campos.");
	            return;
	        }
			
			String cantidadNormalizada = cantidad.replace(",", ".");
	        double cantidadNum;
	        try {
	            cantidadNum = Double.parseDouble(cantidadNormalizada);
	        } catch (NumberFormatException x) {
	            errorEditarGasto.setText("La cantidad debe ser un número válido.");
	            return;
	        }

	        //Cantidad mayor que cero
	        if (cantidadNum <= 0) {
	            errorEditarGasto.setText("La cantidad debe ser mayor que cero.");
	            return;
	        }
	        
	        LocalDate fecha = fechaEditGasto.getValue();

	        if (fecha == null) {
	            errorEditarGasto.setText("El campo fecha no es válido");
	            return;
	        }
	        
			
			controlador.editarGasto(this.gasto.getId(), descripcion, categoriaEdit.getValue(), cantidadNum, fecha);
			
			Stage stage = (Stage) guardarBtn.getScene().getWindow();
		    stage.close();
		});	
		
		
    }
	
	
	public void initData(Gasto gastoSeleccionado, ControladorDeModelo controlador) {
		this.gasto = gastoSeleccionado;
		this.controlador = controlador;
		cantidadEdit.setText(String.valueOf(this.gasto.getCantidad()));
		descripcionEdit.setText(this.gasto.getDescripcion());
		categoriaEdit.setValue(this.gasto.getCategoria().toString());
		fechaEditGasto.setValue(this.gasto.getFecha());
	}
	
	
	
		
//	private void guardarCambios() {
//        // actualizamos el objeto con los nuevos valores
//        gasto.setCantidad(Double.parseDouble(cantidadEdit.getText()));
//        gasto.setDescripcion(descripcionEdit.getText());
//        gasto.setCategoria(categoriaEdit.getValue());
//
//        // cerramos la ventana
//        Stage stage = (Stage) guardarBtn.getScene().getWindow();
//        stage.close();
//    }
	
	
	
}
