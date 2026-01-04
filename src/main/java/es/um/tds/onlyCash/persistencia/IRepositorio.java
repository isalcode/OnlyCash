package es.um.tds.onlyCash.persistencia;

import java.util.List;

public interface IRepositorio<T> {
	void add(T entidad);
    void remove(T entidad);
    List<T> getAll();

}
