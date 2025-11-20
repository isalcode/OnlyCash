package es.um.tds.onlyCash.vista;

import java.io.IOException;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditarGastoController {
	
	private ControladorDeModelo controlador;
	private Gasto gasto;
	
	
	
	@FXML
	private TextField cantidadEdit;
	
	@FXML
	private TextField descripcionEdit;
	
	@FXML
	private ChoiceBox<String> categoriaEdit;
	
	@FXML
	private Button guardarBtn;
	
	@FXML
    public void initialize() {
		categoriaEdit.getItems().addAll("Trasnporte", "Alimentación", "Entretenimiento");
		
		
		guardarBtn.setOnAction(e -> {
			controlador.editarGasto(this.gasto.getId(), descripcionEdit.getText(), categoriaEdit.getValue(), Double.parseDouble(cantidadEdit.getText()));
			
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
