package databaseFelipe;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {
    public static Connection getConnection() {
        Connection connection = null;
        try {
            String url = "jdbc:mysql://10.250.3.67/system_pruebas01?serverTimezone=UTC";
            connection = DriverManager.getConnection(url, "aprendiz", "Savia.2024*");
            System.out.println("¡Conexión a la base de datos exitosa!");
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
