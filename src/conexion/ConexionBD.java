package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/trabajofinalbasededatos";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "panconchoclo"; // pongan su password de MySQL si tienen

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}   