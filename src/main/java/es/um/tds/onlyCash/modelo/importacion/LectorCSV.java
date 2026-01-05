package es.um.tds.onlyCash.modelo.importacion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LectorCSV {
	
	public List<String[]> leerFicheroCSV(File fichero) {
        if (fichero == null || !fichero.exists()) {
            return Collections.emptyList();
        }

        List<String[]> filas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            br.readLine(); 
            
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                
                String[] columnas = linea.split(","); 
                filas.add(columnas);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
        return filas;
    }
}
