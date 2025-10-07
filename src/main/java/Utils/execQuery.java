package Utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class execQuery {

    // Metodo para consultas sencillas
    public static String executeSingleStringQuery(String query) {
        Connection conn = DatabaseC.getConnection();
        String result = null;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                result = rs.getString(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al ejecutar la consulta: " + e.getMessage());
        }
        return result;
    }
}