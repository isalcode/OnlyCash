package es.um.tds.onlyCash.persistencia;

import java.util.List;

public interface IRepositorio<T> {
	void add(T entidad);
    void remove(T entidad);
    void update(T entidad); // Necesario para edición [cite: 10]
    List<T> getAll();

}
