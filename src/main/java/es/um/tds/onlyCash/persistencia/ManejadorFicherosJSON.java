package es.um.tds.onlyCash.persistencia;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class ManejadorFicherosJSON {

    private static final ObjectMapper mapper;
    private static ManejadorFicherosJSON instancia;
    
    
    public static ManejadorFicherosJSON getInstancia() {
		if(instancia==null) {
			instancia = new ManejadorFicherosJSON();
		} return instancia;
	}
    
    static {
        mapper = new ObjectMapper();

        mapper.registerModule(new JavaTimeModule());

        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public <T> void guardar(String ruta, List<T> datos) {
        try {
            mapper.writeValue(new File(ruta), datos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public <T> List<T> cargar(String ruta, TypeReference<List<T>> typeRef) {
        File file = new File(ruta);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try {
            return mapper.readValue(file, typeRef);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}