package org.example.luteria.model.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
    private static final Properties CONFIG = new Properties();

    static{
        try (InputStream entrada = ConexionBD.class.getResourceAsStream("/db.properties")) {
            if (entrada == null){
                throw new IllegalStateException("no se encontró db.properties. Revisa src/main/resources");
            }
            CONFIG.load(entrada);

        }catch (IOException e){
            throw new IllegalStateException("no se pudo leer db.properties");

        }
    }

    private ConexionBD(){
    }

    private static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(
                CONFIG.getProperty("db.url"),
                CONFIG.getProperty("db.user"),
                CONFIG.getProperty("db.password"));
    }

}
