package es.um.tds.onlyCash.controlador.comandos;

public class ComandoAyuda implements IComando {
    @Override
    public String ejecutar(String[] args) {
        return "Comandos disponibles:\n" +
               "  addgasto [Cant] [Cat] [Desc] [Fecha] -> Añadir gasto.\n" +
               "  lsgastos -> Listar los gastos registrados. \n" +
               "  addcategoria [Nombre] -> Cre ar una categoria \n" +
               "  clear -> Limpiar pantalla.";
    }
}