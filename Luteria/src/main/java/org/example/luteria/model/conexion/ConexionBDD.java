package org.example.luteria.model.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBDD {

    private static final Properties PROPERTIES = new Properties();

    static{
        try(InputStream input = ConexionBDD.class.getClassLoader().getResourceAsStream("db.properties")){
            if(input== null){
                throw new RuntimeException("Error: No se encontro el archivo db.properties.");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error al leer el archivo db.properties: " + e.getMessage());
        }
    }

    private ConexionBDD(){

    }
    public static Connection getConnection() throws SQLException{
        String url = PROPERTIES.getProperty("db.url");
        String user = PROPERTIES.getProperty("db.user");
        String password = PROPERTIES.getProperty("db.password");
        ///Por probar: que pasa si no se sube db.properties al github. Deberia fallar, pero eso romperia el programa...
        return DriverManager.getConnection(url, user, password);
    }
}
