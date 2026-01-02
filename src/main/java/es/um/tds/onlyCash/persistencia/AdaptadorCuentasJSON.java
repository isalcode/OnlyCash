package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import es.um.tds.onlyCash.modelo.CuentaCompartida;

public class AdaptadorCuentasJSON implements ICuentasRepositorio{
	
	public static AdaptadorCuentasJSON instancia;
	public List<CuentaCompartida> cuentas;
	private static final String RUTA_FICHERO = "cuentas_compartidas.json";
    private ObjectMapper mapper;
	
	public static AdaptadorCuentasJSON getInstancia() {
		if(instancia==null) {
			instancia = new AdaptadorCuentasJSON();
		} return instancia;
	}
	
	private AdaptadorCuentasJSON() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        cuentas = new ArrayList<>();
        cargarDatos();
	}
	

	@Override
	public void add(CuentaCompartida cuenta) {
		cuentas.add(cuenta);
		guardarDatos();
	}

	@Override
	public void remove(CuentaCompartida cuenta) {
		cuentas.removeIf(c -> c.getId() == cuenta.getId());
        guardarDatos();
	}

	@Override
	public void update(CuentaCompartida cuenta) {
		// TODO Auto-generated method stub
		guardarDatos();
	}

	@Override
	public List<CuentaCompartida> getAll() {
		return Collections.unmodifiableList(cuentas);
	}

	@Override
	public CuentaCompartida bucarPorId(int id) {
		return cuentas.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
	}
	
	private void cargarDatos() {
        File fichero = new File(RUTA_FICHERO);
        if (fichero.exists()) {
            try {
                cuentas = mapper.readValue(fichero, new TypeReference<List<CuentaCompartida>>() {});
                
                // ACTUALIZAR CONTADOR PARA EVITAR IDs DUPLICADOS
                if (!cuentas.isEmpty()) {
                    int maxId = cuentas.stream()
                                       .mapToInt(CuentaCompartida::getId)
                                       .max()
                                       .orElse(0);
                    CuentaCompartida.establecerContador(maxId);
                }
                
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
	
	private void guardarDatos() {
        try {
            mapper.writeValue(new File(RUTA_FICHERO), cuentas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	

}
