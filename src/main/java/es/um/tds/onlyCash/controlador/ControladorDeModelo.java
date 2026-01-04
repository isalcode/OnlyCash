package es.um.tds.onlyCash.controlador;


import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.CuentaCompartida;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.HistorialAlertas;
import es.um.tds.onlyCash.modelo.RepositorioCategorias;
import es.um.tds.onlyCash.modelo.RepositorioCuentasCompartidas;
import es.um.tds.onlyCash.modelo.RepositorioGastos;
import es.um.tds.onlyCash.modelo.RepositorioLimites;
import es.um.tds.onlyCash.modelo.importacion.FactoriaImportadores;
import es.um.tds.onlyCash.modelo.importacion.IImportador;
import es.um.tds.onlyCash.modelo.limites.FactoriaLimites;
import es.um.tds.onlyCash.modelo.limites.ILimite;

public class ControladorDeModelo {
	
	private static ControladorDeModelo instancia;
	RepositorioGastos repositorioGastos = RepositorioGastos.getInstancia();
	RepositorioCategorias repositorioCategorias = RepositorioCategorias.getInstancia();
	RepositorioLimites repositorioLimites = RepositorioLimites.getInstancia();
	HistorialAlertas historialAlertas = HistorialAlertas.getInstancia();
	RepositorioCuentasCompartidas repositorioCuentas = RepositorioCuentasCompartidas.getInstancia();
	FactoriaImportadores factoriaImportadores = FactoriaImportadores.getInstancia();
	FactoriaLimites factoriaLimites = FactoriaLimites.getInstancia();

	
	private ControladorDeModelo() {}
	
	//patrón Singleton
	public static ControladorDeModelo getInstancia(){
	  		
	  		if(instancia==null) {
	  			instancia = new ControladorDeModelo();
	  		}
	  		return instancia;
	  	}
	
	//GASTOS
	
	//Método para añadir gasto
	public List<ILimite> addGasto(String descripcion, String nombreCategoria, double cantidad, LocalDate fecha) {
		Categoria categoria = null;
		if(repositorioCategorias.getNombreCategorias().stream()
				.anyMatch(c->c.equalsIgnoreCase(nombreCategoria))) {
			categoria = repositorioCategorias.getCategoria(nombreCategoria);
		} else {
			categoria = new Categoria(nombreCategoria);
		}
		
		Gasto gasto = new Gasto(descripcion, categoria, cantidad, fecha);
		repositorioGastos.registrarGasto(gasto);
		//añadimos el gasto a su categoría correspondiente
		categoria.addGasto(gasto);
		
		return LimitesSuperados();
	
	}
	
	//Método para editar gasto
	public void editarGasto(int id, String descripcion, String nombreCategoria, double cantidad, LocalDate fecha) {
		Categoria categoriaAnt = repositorioGastos.buscarGastoPorId(id).getCategoria();
		List<String> cats = repositorioCategorias.getNombreCategorias();
		Categoria categoria = null;
		if(cats.stream()
				.anyMatch(c->c.equalsIgnoreCase(nombreCategoria))) {
			categoria = repositorioCategorias.getCategoria(nombreCategoria);
		} else {
			categoria = new Categoria(nombreCategoria);
		}
		
		Gasto gastoAnt = repositorioGastos.buscarGastoPorId(id);
		if(categoriaAnt.equals(categoria)) {
			repositorioGastos.editarGasto(id, descripcion, categoria, cantidad, fecha);
		} else {
			//eliminamos de la lista anterior
			categoriaAnt.borrarGasto(gastoAnt);
			repositorioGastos.editarGasto(id, descripcion, categoria, cantidad, fecha);
			//añadimos a la nueva lista
			Gasto gasto = repositorioGastos.buscarGastoPorId(id);
			categoria.addGasto(gasto);
			
		}
		
		
	}
	
	//Método para borrar gasto
	public void borrarGasto(int idGasto) {
		Gasto gasto = repositorioGastos.buscarGastoPorId(idGasto);
		Categoria cat = gasto.getCategoria();
		cat.borrarGasto(gasto);
		repositorioGastos.eliminarGasto(gasto.getId());
	}
	
	//Método para crear nuevas categorias
	public boolean addNuevaCategoria(String nombreCategoria) {
		String nombreLimpio = nombreCategoria.trim();
		if(repositorioCategorias.getNombreCategorias().stream()
				.noneMatch(c->c.equalsIgnoreCase(nombreLimpio))) {
			
			String nombreBonito = nombreLimpio.substring(0, 1).toUpperCase() 
                    + nombreLimpio.substring(1).toLowerCase();
			
			Categoria categoria = new Categoria(nombreBonito);
			repositorioCategorias.guardarCategoria(categoria);
			return true;
		}
		return false;
	}
	
	public List<String> getNombreCategorias(){
		return repositorioCategorias.getNombreCategorias();
	}
	
	//Método para borrar categorías
	public boolean borrarCategoria(Categoria categoria) {
		return repositorioCategorias.borrarCategoria(categoria);
	}
	
	//Método para obtener la categoría según el nombre
	public Categoria getCategoria(String nombre) {
		return repositorioCategorias.getCategoria(nombre);
	}
	
	//Métodos de filtrado
	public List<Gasto> filtrarGastos(List<String> listaCategorias, List<String> listaMeses) {
		if(!listaCategorias.isEmpty()) {
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> repositorioCategorias.getCategoria(nombre)).collect(Collectors.toList());
			if(listaMeses.isEmpty()) {
				return repositorioGastos.filtrarGastosCategoria(listaCat);
			} else {
				return repositorioGastos.filtrarGastosMesesCategorias(listaMeses, listaCat);
			}
		} else {
			return repositorioGastos.filtrarGastosMeses(listaMeses);
		}
		
		
	}
	
	public List<Gasto> filtrarGastosIntervalo(List<String> listaCategorias, LocalDate fecha1, LocalDate fecha2){
		if(listaCategorias.isEmpty()) {
			return repositorioGastos.filtrarGastosPorIntervalo(fecha1, fecha2);
		} else {
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> repositorioCategorias.getCategoria(nombre)).collect(Collectors.toList());
			return repositorioGastos.filtrarGastosIntervaloCategorias(fecha1, fecha2, listaCat);
		}
	}
	
	public List<ILimite> importarGastos(File fichero) {
	    IImportador importador = factoriaImportadores.crearImportador(fichero);
	    
	    // Si no hay importador, devolvemos una lista vacía para no romper nada
	    if(importador == null) {
	        return new ArrayList<>(); 
	    }
	    
	    List<Gasto> nuevosGastos = importador.importarGastos(fichero);
	    
	    if(nuevosGastos!=null && !nuevosGastos.isEmpty()) {
		    for(Gasto g : nuevosGastos) {
		    	if (g.getCategoria() != null) {
		            String nombreCat = g.getCategoria().getTipo();
		            Categoria categoriaReal = this.getCategoria(nombreCat);
		            
		            if (categoriaReal != null) {
	                    g.setCategoria(categoriaReal);
	                    categoriaReal.addGasto(g);
	                }
		        }
		    	
		    	
		        repositorioGastos.registrarGasto(g);
		        
		    }
	    }
		    
	    return LimitesSuperados();
	}
	
	// LIMITES
	
	//Definir un limite
	public int addLimite(double cantidad, String tipo, String nombreCategoria) {
		ILimite limite = null;
		
		if(nombreCategoria == null) {
			limite = factoriaLimites.getLimite(tipo.toLowerCase());
			limite.setCantidad(cantidad);
		} else {
			Categoria categoria = new Categoria(nombreCategoria);
			limite = factoriaLimites.getLimite(tipo.toLowerCase()+"categoria");
			limite.setCategoria(categoria);
			limite.setCantidad(cantidad);
		}
		
		repositorioLimites.guardarLimite(limite);
		//System.out.println("Limite nuevo: " + cantidad + " | " + tipoLim + " | " + categoria);
		
		return limite.getId();
	}
	
	
	public void actualizarLimite(ILimite limite) {
	    repositorioLimites.actualizarLimite(limite);
	}
	
	
	//Recorrer limites y recopilar los que han sido superados
	public List<ILimite> LimitesSuperados() {
		List<ILimite> nuevosSuperados = new ArrayList<>();
		
		for(ILimite limite : repositorioLimites.getLimites()) {
			if(limite.calcular()) {
				repositorioLimites.actualizarLimite(limite);
				historialAlertas.addAlerta(limite);
				nuevosSuperados.add(limite);
			}
		}
		return nuevosSuperados;
	}
	
	
	//Manejar historial de alertas
	public List<ILimite> getAlertas(){
		return historialAlertas.getAlertas();
	}
	
	//añadir una alerta al historial
	public void addAlertaHistorial(ILimite alerta) {
		historialAlertas.addAlerta(alerta);
	}
	

	//Recuperar texto del límite
	public String getTextoLimiteNotificación(ILimite limite) {
		return limite.getTextoNotificacion();
	}
	
	//Recuperar texto del límite guardado
	public String getTextoLimiteGuardado(ILimite limite) {
		return limite.getTextoGuardado();
	}
	
	//Conseguir todos los límites
	public List<ILimite> getLimites(){
		return repositorioLimites.getLimites();
	}
	
	//Borrar un limite
	public void borrarLimite(int limiteId) {
		repositorioLimites.borrarLimite(limiteId);
	}
	

	//Conseguir todos los gastos
	public List<Gasto> getGastos(){
		return repositorioGastos.getGastos();
	}
	
	//	CUENTAS COMPARTIDAS
	
	//Creacion de cuenta compartida
	public void crearCuentaCompartida(List<String> personas) {
		CuentaCompartida cuenta = new CuentaCompartida(personas);
		repositorioCuentas.guardarCuenta(cuenta);
	}
	
	//Creación de cuenta compartida con definición de porcentajes
	public void crearCuentaCompartidaPorcentajes(Map<String, Double> personasXporcentajes) {
		CuentaCompartida cuenta = new CuentaCompartida(personasXporcentajes);
		repositorioCuentas.guardarCuenta(cuenta);
	}
	
	//Repartir los gastos
	public void addGastoCuentaCompartida(int id, String pagador, double cantidad) {
		repositorioCuentas.addGastoCuentaComp(id, pagador, cantidad);
	}
	
	//Devolver lista de cuentas compartidas
	public List<CuentaCompartida> getCuentasCompartidas(){
		return repositorioCuentas.getCuentasCompartidas();
	}
	
	//Borrar cuentas compartidas
	public void borrarCuentaComp(int id) {
		repositorioCuentas.borrarCuentaComp(id);
	}
	
	//Recoger el id de una cuenta
	public int getIdCuenta(CuentaCompartida cuenta) {
		return repositorioCuentas.getIdCuenta(cuenta);
	}
	
	//Importacion de gastos
		//XML
		//JSON

}
