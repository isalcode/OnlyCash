package es.um.tds.onlyCash.controlador.comandos;

import java.util.List;
import es.um.tds.onlyCash.controlador.ControladorDeModelo;
import es.um.tds.onlyCash.modelo.Gasto;

public class ComandoListGastos implements IComando {

    @Override
    public String ejecutar(String[] args) {
        List<Gasto> lista = ControladorDeModelo.getInstancia().getGastos();

        if (lista.isEmpty()) {
            return "No hay gastos registrados.";
        }

        StringBuilder sb = new StringBuilder();
        
        // Cabecera ajustada para ID
        // %-5s significa: String alineado a izquierda, espacio reservado de 5 caracteres
        sb.append(String.format("%-5s | %-12s | %-10s | %-15s | %s\n", "ID", "FECHA", "IMPORTE", "CATEGORÍA", "DESCRIPCIÓN"));
        sb.append("------+--------------+------------+-----------------+--------------------\n");

        for (Gasto g : lista) {
            
            String linea = String.format("%-5d | %-12s | %9.2f€ | %-15s | %s", 
                                         g.getId(),       // Usamos el ID real
                                         g.getFecha().toString(),
                                         g.getCantidad(), 
                                         g.getCategoria(), 
                                         g.getDescripcion());
            
            sb.append(linea).append("\n");
        }

        sb.append("\nTotal: " + lista.size() + " gastos.");
        return sb.toString();
    }
}
