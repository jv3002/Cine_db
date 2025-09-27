package cine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/Cine_DB?useTimezone=true&serverTimezone=UTC&useSSL=false";
    private static final String USER = "root"; // cambia según tu usuario
    private static final String PASS = ""; // cambia contraseña

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // carga driver
        } catch (ClassNotFoundException e) {
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
