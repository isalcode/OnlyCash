package es.um.tds.onlyCash.controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.FactoriaCategorias;
import es.um.tds.onlyCash.modelo.FactoriaGastos;
import es.um.tds.onlyCash.modelo.FactoriaLimites;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.Limite;
import es.um.tds.onlyCash.modelo.RepositorioCategorias;
import es.um.tds.onlyCash.modelo.RepositorioGastos;
import es.um.tds.onlyCash.modelo.RepositorioLimites;
import es.um.tds.onlyCash.modelo.TipoLimite;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class ControladorDeModelo {
	
	//private RepositorioGastos repoGastos;
	//private RepositorioLimites repoLimites;
	
	//Método para añadir gasto
	public void addGasto(String descripcion, String nombreCategoria, double cantidad) {
		
		Categoria categoria = FactoriaCategorias.crearCategoria(nombreCategoria);
		Gasto gasto = FactoriaGastos.crearGasto(descripcion, categoria, cantidad);
		RepositorioGastos.guardarGasto(gasto);
		
	}
	
	//Método para editar gasto
	
	//Método para borrar gasto
	public void borrarGasto(int idGasto) {
		RepositorioGastos.eliminarGasto(idGasto);
	}
	
	//Método para crear nuevas categorias
	public void addNuevaCategoria(String nombreCategoria) {
		Categoria categoria = FactoriaCategorias.crearCategoria(nombreCategoria);
		RepositorioCategorias.guardarCategoria(categoria);
	}
	
	//Filtrar 
	public List<Gasto> filtrarGastos(List<String> listaCategorias, List<String> listaMeses) {
		if(!listaCategorias.isEmpty()) {
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> FactoriaCategorias.crearCategoria(nombre)).collect(Collectors.toList());
			if(listaMeses.isEmpty()) {
				return RepositorioGastos.filtrarGastosCategoria(listaCat);
			} else {
				return RepositorioGastos.filtrarGastosMesesCategorias(listaMeses, listaCat);
			}
		} else {
			return RepositorioGastos.filtrarGastosMeses(listaMeses);
		}
		
		
	}
	
	public List<Gasto> filtrarGastosIntervalo(List<String> listaCategorias, LocalDate fecha1, LocalDate fecha2){
		if(listaCategorias.isEmpty()) {
			return RepositorioGastos.filtrarGastosPorIntervalo(fecha1, fecha2);
		} else {
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> FactoriaCategorias.crearCategoria(nombre)).collect(Collectors.toList());
			return RepositorioGastos.filtrarGastosIntervaloCategorias(fecha1, fecha2, listaCat);
		}
	}
	//Definir un limite
	public void addLimite(double cantidad, String tipo, String nombreCategoria) {
		TipoLimite tipoLim;
		if(nombreCategoria.equals("Sin categoría")) {
			if(tipo.equals("Mensual")) {
				tipoLim = TipoLimite.MENSUAL;
			} else {
				tipoLim = TipoLimite.SEMANAL;
			}
		}else {
			if(tipo.equals("Mensual")) {
				tipoLim = TipoLimite.MENSUAL_CATEGORIA;
			} else {
				tipoLim = TipoLimite.SEMANAL_CATEGORIA;
			}
		}
		
		Categoria categoria = FactoriaCategorias.crearCategoria(nombreCategoria);
		Limite limite = FactoriaLimites.crearLimite(cantidad, tipoLim, categoria);
		RepositorioLimites.guardarLimite(limite);
		System.out.println("Limite nuevo: " + cantidad + " | " + tipoLim + " | " + categoria);
	}
	
	
	
	
	//Notificar de un limite
		//y añadirlo al historial
	
	
	//Conseguir todos los gastos
	
	public List<Gasto> getGastos(){
		return RepositorioGastos.getGastos();
	}
	
	
	//Creacion de cuenta compartida
	
	//Repartir los gastos
	
	//Importacion de gastos
		//XML
		//JSON

}
