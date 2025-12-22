package es.um.tds.onlyCash.controlador;


import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.modelo.Categoria;
import es.um.tds.onlyCash.modelo.CuentaCompartida;
import es.um.tds.onlyCash.modelo.Gasto;
import es.um.tds.onlyCash.modelo.HistorialAlertas;
import es.um.tds.onlyCash.modelo.Limite;
import es.um.tds.onlyCash.modelo.RepositorioCategorias;
import es.um.tds.onlyCash.modelo.RepositorioCuentasCompartidas;
import es.um.tds.onlyCash.modelo.RepositorioGastos;
import es.um.tds.onlyCash.modelo.RepositorioLimites;
import es.um.tds.onlyCash.modelo.TipoLimite;

public class ControladorDeModelo {
	
	private static ControladorDeModelo instancia;
	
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
	public void addGasto(String descripcion, String nombreCategoria, double cantidad, LocalDate fecha) {
		Categoria categoria = null;
		if(RepositorioCategorias.getNombreCategorias().stream()
				.anyMatch(c->c.equalsIgnoreCase(nombreCategoria))) {
			categoria = RepositorioCategorias.getCategoria(nombreCategoria);
		} else {
			categoria = new Categoria(nombreCategoria);
		}
		
		Gasto gasto = new Gasto(descripcion, categoria, cantidad, fecha);
		RepositorioGastos.guardarGasto(gasto);
		//añadimos el gasto a su categoría correspondiente
		categoria.addGasto(gasto);
	
	}
	
	//Método para editar gasto
	public void editarGasto(int id, String descripcion, String nombreCategoria, double cantidad, LocalDate fecha) {
		Categoria categoriaAnt = RepositorioGastos.buscarGastoPorId(id).getCategoria();
		List<String> cats = RepositorioCategorias.getNombreCategorias();
		Categoria categoria = null;
		if(cats.stream()
				.anyMatch(c->c.equalsIgnoreCase(nombreCategoria))) {
			categoria = RepositorioCategorias.getCategoria(nombreCategoria);
		} else {
			categoria = new Categoria(nombreCategoria);
		}
		
		Gasto gastoAnt = RepositorioGastos.buscarGastoPorId(id);
		if(categoriaAnt.equals(categoria)) {
			RepositorioGastos.editarGasto(id, descripcion, categoria, cantidad, fecha);
		} else {
			//eliminamos de la lista anterior
			categoriaAnt.borrarGasto(gastoAnt);
			RepositorioGastos.editarGasto(id, descripcion, categoria, cantidad, fecha);
			//añadimos a la nueva lista
			Gasto gasto = RepositorioGastos.buscarGastoPorId(id);
			categoria.addGasto(gasto);
			
		}
		
		
	}
	
	//Método para borrar gasto
	public void borrarGasto(int idGasto) {
		Gasto gasto = RepositorioGastos.buscarGastoPorId(idGasto);
		Categoria cat = gasto.getCategoria();
		cat.borrarGasto(gasto);
		RepositorioGastos.eliminarGasto(gasto.getId());
	}
	
	//Método para crear nuevas categorias
	public boolean addNuevaCategoria(String nombreCategoria) {
		String nombreLimpio = nombreCategoria.trim();
		if(RepositorioCategorias.getNombreCategorias().stream()
				.noneMatch(c->c.equalsIgnoreCase(nombreLimpio))) {
			
			String nombreBonito = nombreLimpio.substring(0, 1).toUpperCase() 
                    + nombreLimpio.substring(1).toLowerCase();
			
			Categoria categoria = new Categoria(nombreBonito);
			RepositorioCategorias.guardarCategoria(categoria);
			return true;
		}
		return false;
	}
	
	public List<String> getNombreCategorias(){
		return RepositorioCategorias.getNombreCategorias();
	}
	
	//Método para borrar categorías
	public boolean borrarCategoria(Categoria categoria) {
		return RepositorioCategorias.borrarCategoria(categoria);
	}
	
	//Método para obtener la categoría según el nombre
	public Categoria getCategoria(String nombre) {
		return RepositorioCategorias.getCategoria(nombre);
	}
	
	//Métodos de filtrado
	public List<Gasto> filtrarGastos(List<String> listaCategorias, List<String> listaMeses) {
		if(!listaCategorias.isEmpty()) {
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> RepositorioCategorias.getCategoria(nombre)).collect(Collectors.toList());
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
			List<Categoria> listaCat = listaCategorias.stream().map(nombre -> RepositorioCategorias.getCategoria(nombre)).collect(Collectors.toList());
			return RepositorioGastos.filtrarGastosIntervaloCategorias(fecha1, fecha2, listaCat);
		}
	}
	
	// LIMITES
	
	//Definir un limite
	public int addLimite(double cantidad, String tipo, String nombreCategoria) {
		TipoLimite tipoLim;
		if(nombreCategoria == null) {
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
		
		Limite limite = null;
		
		if(nombreCategoria == null) {
			limite = new Limite(cantidad, tipoLim);
		} else {
			Categoria categoria = new Categoria(nombreCategoria);
			limite = new Limite(cantidad, tipoLim, categoria);
		}
		
		RepositorioLimites.guardarLimite(limite);
		//System.out.println("Limite nuevo: " + cantidad + " | " + tipoLim + " | " + categoria);
		
		return limite.getId();
	}
	
	//Auxiliar para los limites
	public static boolean isSameWeek(LocalDate d1, LocalDate d2, Locale locale) {
	    WeekFields wf = WeekFields.of(locale);
	    //Truncamos ambas fechas al primer día de su semana respectiva
	    LocalDate start1 = d1.with(wf.dayOfWeek(), 1);
	    LocalDate start2 = d2.with(wf.dayOfWeek(), 1);

	    return start1.equals(start2);
	}
	
	//Recorrer limites y recopilar los que han sido superados
	public List<Limite> LimitesSuperados() {
		List<Limite> superados = new LinkedList<>();
		List<Limite> limites = RepositorioLimites.getLimites();
		limites.stream().filter(l -> isLimiteSuperado(l.getId()) && !l.getSuperado()).forEach(l -> {
			superados.add(l);
			l.setSuperado(true);
		});
		return superados;
	}
	
	//Calcular si se ha superado un limite
	public boolean isLimiteSuperado(int limiteId) {
		boolean superado = false;
		Limite limite = RepositorioLimites.buscarLimitePorId(limiteId);
		switch(limite.getTipo()) {
		case SEMANAL: {
			if(RepositorioGastos.cantidadGastosSemana() > limite.getCantidad()) {
				superado = true;
				limite.setFechaSuperacion(LocalDate.now());
			} else {
				limite.setSuperado(false);//se vuelve a poner como no superado
			}
			if(limite.getSuperado() && isSameWeek(limite.getFechaSuperacion(), LocalDate.now(), Locale.UK)) {
				superado = false;//ya se ha superado esta misma semana
			} else {
				limite.setFechaSuperacion(LocalDate.now());
			}
		}
		break;
		case MENSUAL: {
			if(RepositorioGastos.cantidadGastosMes() > limite.getCantidad()) {
				superado = true;
				limite.setFechaSuperacion(LocalDate.now());
			} else {
				limite.setSuperado(false);//se vuelve a poner como no superado
			}
			if(limite.getSuperado() && limite.getFechaSuperacion().getMonth().equals(LocalDate.now().getMonth())) {
				superado = false;//ya se ha superado esta misma semana
			} else {
				limite.setFechaSuperacion(LocalDate.now());
			}
		}
		break;
		case SEMANAL_CATEGORIA: {
			if(RepositorioGastos.cantidadGastosSemanaCategoria(limite.getCategoria()) > limite.getCantidad()) {
				superado = true;
				limite.setFechaSuperacion(LocalDate.now());
			} else {
				limite.setSuperado(false);//se vuelve a poner como no superado
			}
			if(limite.getSuperado() && isSameWeek(limite.getFechaSuperacion(), LocalDate.now(), Locale.UK)) {
				superado = false;//ya se ha superado esta misma semana
			} else {
				limite.setFechaSuperacion(LocalDate.now());
			}
		}
		break;
		case MENSUAL_CATEGORIA: {
			if(RepositorioGastos.cantidadGastosMesCategoria(limite.getCategoria()) > limite.getCantidad()) {
				superado = true;
				limite.setFechaSuperacion(LocalDate.now());
			} else {
				limite.setSuperado(false);//se vuelve a poner como no superado
			}
			if(limite.getSuperado() && limite.getFechaSuperacion().getMonth().equals(LocalDate.now().getMonth())) {
				superado = false;//ya se ha superado esta misma semana
			} else {
				limite.setFechaSuperacion(LocalDate.now());
			}
		}
		break;
		}
		return superado;
	}
	
	//Manejar historial de alertas
	public List<Limite> getAlertas(){
		HistorialAlertas historial = HistorialAlertas.getInstancia();
		return historial.getAlertas();
	}
	
	//añadir una alerta al historial
	public void addAlertaHistorial(Limite alerta) {
		HistorialAlertas historial = HistorialAlertas.getInstancia();
		historial.addAlerta(alerta);
	}
	

	//Recuperar texto del límite
	public String getTextoLimiteNotificación(Limite limite) {
		return limite.getTextoNotificacion();
	}
	
	//Recuperar texto del límite guardado
	public String getTextoLimiteGuardado(Limite limite) {
		return limite.getTextoGuardado();
	}
	
	//Conseguir todos los límites
	public List<Limite> getLimites(){
		return RepositorioLimites.getLimites();
	}
	
	//Borrar un limite
	public void borrarLimite(int limiteId) {
		RepositorioLimites.borrarLimite(limiteId);
	}
	

	//Conseguir todos los gastos
	public List<Gasto> getGastos(){
		return RepositorioGastos.getGastos();
	}
	
	//	CUENTAS COMPARTIDAS
	
	//Creacion de cuenta compartida
	public void crearCuentaCompartida(List<String> personas) {
		CuentaCompartida cuenta = new CuentaCompartida(personas);
		RepositorioCuentasCompartidas.guardarCuenta(cuenta);
	}
	
	//Creación de cuenta compartida con definición de porcentajes
	public void crearCuentaCompartidaPorcentajes(Map<String, Double> personasXporcentajes) {
		CuentaCompartida cuenta = new CuentaCompartida(personasXporcentajes);
		RepositorioCuentasCompartidas.guardarCuenta(cuenta);
	}
	
	//Repartir los gastos
	public void addGastoCuentaCompartida(int id, String pagador, double cantidad) {
		RepositorioCuentasCompartidas.addGastoCuentaComp(id, pagador, cantidad);
	}
	
	//Devolver lista de cuentas compartidas
	public List<CuentaCompartida> getCuentasCompartidas(){
		return RepositorioCuentasCompartidas.getCuentasCompartidas();
	}
	
	//Borrar cuentas compartidas
	public void borrarCuentaComp(int id) {
		RepositorioCuentasCompartidas.borrarCuentaComp(id);
	}
	
	//Recoger el id de una cuenta
	public int getIdCuenta(CuentaCompartida cuenta) {
		return RepositorioCuentasCompartidas.getIdCuenta(cuenta);
	}
	
	//Importacion de gastos
		//XML
		//JSON

}
