package es.um.tds.onlyCash.controlador.comandos;

public class ComandoAyuda implements IComando {
    @Override
    public String ejecutar(String[] args) {
        return "Comandos disponibles:\n" +
               "  addgasto [Cant] [Cat] [Desc] [Fecha] -> Añadir gasto.\n" +
               "  lsgastos -> Listar los gastos registrados" +
               "  clear -> Limpiar pantalla.";
    }
}