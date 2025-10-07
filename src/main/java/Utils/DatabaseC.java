package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseC {

    private static Connection connection = null;
    private static final String DB_URL = "jdbc:mysql://10.250.3.67/system_pruebas01?serverTimezone=UTC";
    private static final String USER = "aprendiz";
    private static final String PASS = "Savia.2024*";

    // Constructor privado para evitar instanciación

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Carga el driver de la base de datos
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DB_URL, USER, PASS);
                System.out.println("Conexión a la base de datos exitosa.");
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("Error al conectar con la base de datos: " + e.getMessage());
                // Considera lanzar una RuntimeException para detener las pruebas
                throw new RuntimeException("No se pudo establecer la conexión con la base de datos.", e);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null; // Reinicia la instancia para posibles futuras conexiones
                System.out.println("Conexión a la base de datos cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}