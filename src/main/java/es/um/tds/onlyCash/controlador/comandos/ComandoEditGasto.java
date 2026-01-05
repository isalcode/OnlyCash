 package es.um.tds.onlyCash.controlador.comandos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.persistencia.RepositorioCategorias;
import es.um.tds.onlyCash.persistencia.RepositorioGastos;

public class ComandoEditGasto implements IComando{

	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	RepositorioGastos repositorio = RepositorioGastos.getInstancia();
	
	@Override
	public String ejecutar(String[] args) {
		
		if(args.length<5 || args.length>6) {
			return "USO: editgasto [ID] [Cantidad] [Categoria] [Fecha(opcional)]";
		}
		
		
		
		LocalDate fecha = null;
		
		try {
		
			int id = Integer.parseInt(args[1]);
			String cantidadString = args[2].replace(',', '.');
			double cantidad = Double.parseDouble(cantidadString);
			String cat = args[3];
			String desc = args[4];
			
			if(repositorio.buscarGastoPorId(id)==null) {
				return "No existe ningún gasto con id " + id;
			}
			
			
			if(args.length==6) {
				String fechaString = args[5];
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	            fecha = LocalDate.parse(fechaString, formatter);
			} else {
				fecha = repositorio.buscarGastoPorId(id).getFecha();
			}
			
			controlador.editarGasto(id, desc, cat, cantidad, fecha);
			
			return "Gasto editado correctamente \n"
			+ "ID: " + id + " Cantidad: " + cantidad + " Categoria: " + controlador.getCategoria(cat) + " Descripción: " + desc;
			
			}catch(NumberFormatException e) {
				return "La cantidad debe ser un número válido";
			}catch (DateTimeParseException e) {
				return "";
			}catch (Exception e) {
				return "Error inesperado";
		}
		
		
	}

}
