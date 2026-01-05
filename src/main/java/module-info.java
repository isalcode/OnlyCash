module es.um.tds.cuentaConmigo {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.base;
	
	
	//Cosas de Jackson
	requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.datatype.jsr310;
    //jackson limites
    opens es.um.tds.onlyCash.modelo.limites to com.fasterxml.jackson.databind;
    exports es.um.tds.onlyCash.modelo.limites;
    
    
    
    opens es.um.tds.onlyCash.modelo to com.fasterxml.jackson.databind;
    exports es.um.tds.onlyCash.persistencia;
    
    exports es.um.tds.onlyCash.modelo.importacion;
    
    opens es.um.tds to javafx.fxml;
    opens es.um.tds.onlyCash.vista;
    exports es.um.tds;
    exports es.um.tds.onlyCash.vista;
}
