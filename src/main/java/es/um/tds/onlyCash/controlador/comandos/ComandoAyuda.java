package es.um.tds.onlyCash.controlador.comandos;

public class ComandoAyuda implements IComando {
    @Override
    public String ejecutar(String[] args) {
        return "Comandos disponibles:\n" +
               "  addgasto [Cant] [Cat] [Desc] [Fecha] -> Añadir gasto\n" +
               "  lsgastos [Categoria] -> Listar gastos (opcional: listar por categoria) \n" +
               "  addcategoria [Nombre] -> Crear una categoria \n" +
               "  lscategorias -> Listar las categorias existentes \n" +
               "  clear -> Limpiar pantalla.";
    }
}