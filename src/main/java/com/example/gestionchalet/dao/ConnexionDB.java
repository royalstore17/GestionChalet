package com.example.gestionchalet.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {
    private static final String URL = "jdbc:oracle:thin:@gaia.emp.uqtr.ca:1521:coursbd";
    private static final String USER = "SMI1002_010";
    private static final String PASSWORD = "72rxyh92";

    public static Connection getConnexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
