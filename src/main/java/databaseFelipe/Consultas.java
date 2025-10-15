package databaseFelipe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Consultas {

    public static String obtenerCodigoMinsaludAleatorio() {
        String codigo = null;
        String query = "SELECT codigo_min_salud FROM cnt_prestadores cp ORDER BY RAND() LIMIT 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                codigo = rs.getString("codigo_min_salud");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (codigo == null) {
            throw new RuntimeException("No se encontró ningún código en la base de datos.");
        }

        return codigo;
    }

        public static String obtenerRazonSocialAleatoria() {
            String razonSocial = null;
            String query = "SELECT razon_social FROM cnt_prestadores cp ORDER BY RAND() LIMIT 1";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    razonSocial = rs.getString("razon_social");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (razonSocial == null) {
                throw new RuntimeException("No se encontró ninguna razón social en la base de datos.");
            }

            return razonSocial;
        }

 public static String numeroDocumentoIps() {
            String numeroDocumentoIps= null;
            String query = "select numero_documento  from cnt_prestadores cp ORDER BY RAND() LIMIT 1";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                   numeroDocumentoIps = rs.getString("numero_documento");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (numeroDocumentoIps == null) {
                throw new RuntimeException("No se encontró ninguna razón social en la base de datos.");
            }

            return numeroDocumentoIps;
        }

 public static String numeroDocumentoRep() {
            String numeroDocumentoRep= null;
            String query = "\n" +
                    "SELECT numero_documento_rep FROM cnt_prestadores\n" +
                    "WHERE numero_documento_rep IS NOT NULL\n" +
                    "AND numero_documento_rep > 0\n" +
                    "ORDER BY RAND()\n" +
                    "limit 1;";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                   numeroDocumentoRep= rs.getString("numero_documento_rep");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (numeroDocumentoRep == null) {
                throw new RuntimeException("No se encontró ninguna numero documento rep en la base de datos.");
            }

            return numeroDocumentoRep;
        }

public static String Celular() {
            String celular= null;
            String query = "SELECT celular from gn_usuarios gu  where celular is not null and celular >10 ORDER BY RAND() LIMIT 1";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                   celular= rs.getString("celular");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (celular == null) {
                throw new RuntimeException("No se encontró ninguna numero celular en la base de datos.");
            }

            return celular;
        }

public static String Correo() {
            String correo= null;
            String query = "SELECT correo_electronico  from gn_usuarios gu order By RAND() LIMIT 1";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                   correo= rs.getString("correo_electronico");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (correo == null) {
                throw new RuntimeException("No se encontró ninguna numero celular en la base de datos.");
            }

            return correo;
        }

public static String Nombre() {
            String Nombre= null;
            String query = "select nombre from gn_usuarios gu order by RAND() limit 1 ;";

            try (Connection conn = conexionBD.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                   Nombre= rs.getString("nombre");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
            }

            if (Nombre == null) {
                throw new RuntimeException("No se encontró ninguna nombre en la base de datos.");
            }

            return Nombre;
        }



    public static String numeroDocumento() {
        String numeroDocumento= null;
        String query = "select numero_documento from gat_usuarios gu where mae_tipo_documento_valor = \"Cedula Ciudadania\" order by rand() limit 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                numeroDocumento= rs.getString("numero_documento");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (numeroDocumento == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return numeroDocumento;
    }

    public static String comentario() {
        String comentario= null;
        String query = "select comentario  from gat_atencion_historicos gah order by rand()limit 1 ";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                comentario= rs.getString("comentario");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (comentario == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return comentario;
    }
    public static String apellidos() {
        String apellidos= null;
        String query = "select apellidos from gat_usuarios gu order by rand() limit 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                apellidos= rs.getString("apellidos");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (apellidos == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return apellidos;
    }

public static String nombres() {
        String nombres= null;
        String query = "select nombres from gat_usuarios gu order by rand() limit 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                nombres= rs.getString("nombres");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (nombres == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return nombres;
    }
    public static String codigoContrato() {
        String codigoContrato= null;
        String query = "select ma_tecnologia_codigo  from cnt_contrato_notas_tecnicas ccnt order by rand() limit 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                codigoContrato= rs.getString("ma_tecnologia_codigo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (codigoContrato == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return codigoContrato;
    }

 public static String valorContrato() {
        String valorContrato= null;
        String query = "select valor_manual from cnt_contrato_detalles ccd where valor_manual is not null and valor_manual >1000 order by rand() limit 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                valorContrato= rs.getString("valor_manual");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (valorContrato == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return valorContrato;
    }


    public static String perfiles() {
        String perfil= null;
        String query = "select nombre from gn_perfiles gp ORDER BY RAND() LIMIT 1";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                perfil= rs.getString("nombre");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (perfil == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return perfil;
    }
    public static String roles() {
        String roles= null;
        String query = "select nombre from gn_roles gr  ORDER BY RAND() LIMIT 1;";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                roles= rs.getString("nombre");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (roles == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return roles;
    }
 public static String usuario() {
        String usuario= null;
        String query = "SELECT usuario " +
                "FROM gn_usuarios gu " +
                "WHERE usuario NOT REGEXP '[0-9]'" +
                "ORDER BY RAND() " +
                "LIMIT 1;";

        try (Connection conn = conexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                usuario= rs.getString("usuario");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta SQL: " + e.getMessage());
        }

        if (usuario == null) {
            throw new RuntimeException("No se encontró registro en la base de datos.");
        }

        return usuario;
    }

}




