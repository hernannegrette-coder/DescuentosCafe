package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Capa de acceso a la base de datos. Aquí vive todo lo de JDBC para que ni la
 * vista ni la lógica de descuentos tengan que saber cómo se conecta SQLite.
 */
public class GestorBD {

    private final String url;

    public GestorBD(String url) {
        this.url = url;
    }

    /** Base local en el archivo descuentos.db (SQLite lo crea si no existe). */
    public static GestorBD local() {
        return new GestorBD("jdbc:sqlite:descuentos.db");
    }

    /**
     * Abre una conexión, ejecuta una consulta simple y la cierra.
     * Devuelve un mensaje para mostrar en pantalla, tanto si salió bien como si falló.
     */
    public String probarConexion() {
        String sql = "SELECT sqlite_version()";

        // try-with-resources: Connection, Statement y ResultSet se cierran solos,
        // en orden inverso al que se abrieron, incluso si ocurre una excepción.
        try (Connection conexion = DriverManager.getConnection(url);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            if (resultado.next()) {
                return "Conexión exitosa a la base de datos (SQLite " + resultado.getString(1) + ").";
            }
            return "Se abrió la conexión, pero la consulta de prueba no devolvió datos.";

        } catch (SQLException e) {
            return mensajeDeError(e);
        }
    }

    private String mensajeDeError(SQLException e) {
        String detalle = e.getMessage();
        if (detalle != null && detalle.contains("No suitable driver")) {
            return "ERROR de conexión: no se encontró el driver de SQLite. "
                    + "Agrega sqlite-jdbc.jar (carpeta lib) al classpath.";
        }
        return "ERROR de conexión a la base de datos: " + detalle;
    }
}
