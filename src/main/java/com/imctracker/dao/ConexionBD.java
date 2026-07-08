package com.imctracker.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para obtener conexiones a la base de datos MySQL.
 * Utiliza constantes internas para la configuración de conexión.
 */
public class ConexionBD {

    // ── Constantes de configuración ──
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "imc_tracker";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    // URL JDBC completa
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/"
            + DATABASE + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    // Bloque estático para cargar el driver JDBC de MySQL
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC de MySQL. "
                    + "Asegúrese de incluir mysql-connector-java en el classpath.", e);
        }
    }

    /**
     * Obtiene una nueva conexión a la base de datos MySQL.
     *
     * @return objeto Connection activo
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Cierra una conexión de forma segura (sin lanzar excepción).
     *
     * @param conn conexión a cerrar (puede ser null)
     */
    public static void cerrar(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
