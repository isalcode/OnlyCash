package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;
import java.util.stream.Collectors;

import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;

public class ComandoListGastos implements IComando {
		
	ControladorDeModelo controlador = ControladorDeModelo.getInstancia();
	

    @Override
    public String ejecutar(String[] args) {
        List<Gasto> listaGlobal= controlador.getGastos();
        List<Gasto> listaMostrada;
        String titulo;
        
        if(args.length==1) {
        	listaMostrada = listaGlobal;
        	titulo = "LISTADO DE TODOS LOS GASTOS";
        }
        
        else if(args.length==2) {
        	listaMostrada = listaGlobal.stream()
        			.filter(g -> g.getCategoria().getTipo().equalsIgnoreCase(args[1]))
        			.collect(Collectors.toList());
        	titulo = "LISTADO DE LOS GASTOS DE LA CATEGORIA " + args[1].toUpperCase();
        } else {
        	return "USO: lsgastos [Categoria (Opcional)]"	;
        }

        StringBuilder sb = new StringBuilder();
        
        // Cabecera ajustada para ID
        // %-5s significa: String alineado a izquierda, espacio reservado de 5 caracteres
        sb.append(String.format("%-5s | %-12s | %-10s | %-15s | %s\n", "ID", "FECHA", "IMPORTE", "CATEGORÍA", "DESCRIPCIÓN"));
        sb.append("------+--------------+------------+-----------------+--------------------\n");

        for (Gasto g : listaMostrada) {
            
            String linea = String.format("%-5d | %-12s | %-10.2f€ | %-15s | %s", 
                                         g.getId(),       // Usamos el ID real
                                         g.getFecha().toString(),
                                         g.getCantidad(), 
                                         g.getCategoria(), 
                                         g.getDescripcion());
            
            sb.append(linea).append("\n");
        }

        sb.append("\nTotal: " + listaMostrada.size() + " gastos.");
        return sb.toString();
    }
}
