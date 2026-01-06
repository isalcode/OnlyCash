package es.um.tds.onlyCash.comandos;

public class ComandoAyuda implements IComando {
    @Override
    public String ejecutar(String[] args) {
        return "Comandos disponibles:\n" +
               "  addgasto [Cantidad] [Categoría] \"[Descripción]\" [Fecha(dd/MM/YYYY)] -> Añadir gasto (Fecha opcional) \n" +
               "  lsgastos [Categoria] -> Listar gastos (opcional: listar por categoria) \n" +
               "  rmgasto [ID] -> Eliminar el gasto \n" +
               "  addcategoria [Nombre] -> Crear una categoria \n" +
               "  lscategorias -> Listar las categorias existentes \n" +
               "  rmcategoria [Nombre] -> Eliminar la categoria \n" +
               "  addlimite [Cantidad] [Tipo] [Categoria] -> Añadir limite (Categoria opcional) \n" +
               "  lslimite -> Listar limites \n" +
               "  rmlimite [ID] -> Eliminar limite \n" +
               "  editgasto [ID] [Cantidad] [Categoría] \"[Descripción]\" [Fecha(dd/MM/YYYY)] -> Editar gasto (Fecha opcional) \n" + 
               "  import [Ruta]-> Importar datos de gastos\n" + 
               "  clear -> Limpiar pantalla.";
    }
}