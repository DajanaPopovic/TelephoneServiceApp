package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Connection connection=null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Uspješno povezano s bazom podataka!");
            }
        } catch (SQLException e) {
            System.out.println("Greška pri povezivanju: " + e.getMessage());
        }
        return connection;
    }


}

