package org.example.luteria.model.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/luteria";
    private static final String USER = "root";
    private static final String PASS = ""; ///Esto es temporal, no te asustes <3


    private ConexionBD(){}


    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER, PASS);
    }
}
