package bd.edu.seu.flatpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {
    private final String DB_HOST = "localhost";
    private final String DB_NAME = "flatpro";
    private final String DB_USERNAME = "root";
    private final String DB_PASSWORD = "m0nk3yDj@ker";
    private final String DB_URL = "jdbc:mysql://" + DB_HOST + "/" + DB_NAME;

    private static SingletonConnection instance = new SingletonConnection();
    private static Connection connection;

    private SingletonConnection(){
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (SQLException exception){
            System.err.println("Failed to connect database");
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
