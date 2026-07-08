package com.imctracker.dao;

import com.imctracker.modelo.Persona;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * Data Access Object para la tabla 'usuario'.
 * Gestiona el registro, búsqueda y validación de credenciales de los usuarios.
 */
public class UsuarioDAO {

    // ── SQL ──
    private static final String SQL_INSERT =
            "INSERT INTO usuario (nombre_completo, nombre_usuario, edad, sexo, estatura, password, fecha_registro) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_BUSCAR_POR_USUARIO =
            "SELECT * FROM usuario WHERE nombre_usuario = ?";

    // ────────────────────────────────────────────────────────────────────────
    // Métodos públicos
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Registra un nuevo usuario en la base de datos.
     * La contraseña se almacena hasheada con SHA-256.
     *
     * @param persona objeto Persona con los datos del formulario
     * @return true si el registro fue exitoso
     * @throws SQLException si ocurre un error de base de datos
     */
    public boolean registrar(Persona persona) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionBD.getConnection();
            ps = conn.prepareStatement(SQL_INSERT);
            ps.setString(1, persona.getNombreCompleto());
            ps.setString(2, persona.getNombreUsuario());
            ps.setInt(3, persona.getEdad());
            ps.setString(4, persona.getSexo());
            ps.setDouble(5, persona.getEstatura());
            ps.setString(6, hashSHA256(persona.getPassword()));
            ps.setDate(7, Date.valueOf(LocalDate.now()));
            return ps.executeUpdate() > 0;
        } finally {
            cerrarRecursos(null, ps, conn);
        }
    }

    /**
     * Busca un usuario por su nombre de usuario (login).
     *
     * @param nombreUsuario nombre de usuario a buscar
     * @return objeto Persona si existe, null en caso contrario
     * @throws SQLException si ocurre un error de base de datos
     */
    public Persona buscarPorUsuario(String nombreUsuario) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionBD.getConnection();
            ps = conn.prepareStatement(SQL_BUSCAR_POR_USUARIO);
            ps.setString(1, nombreUsuario);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapearPersona(rs);
            }
            return null;
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
    }

    /**
     * Valida las credenciales de inicio de sesión.
     * Compara el hash SHA-256 de la contraseña proporcionada con el almacenado.
     *
     * @param nombreUsuario nombre de usuario
     * @param password      contraseña en texto plano
     * @return objeto Persona si las credenciales son correctas, null si no
     * @throws SQLException si ocurre un error de base de datos
     */
    public Persona validarCredenciales(String nombreUsuario, String password) throws SQLException {
        Persona persona = buscarPorUsuario(nombreUsuario);
        if (persona != null) {
            String hashIngresado = hashSHA256(password);
            if (persona.getPassword().equals(hashIngresado)) {
                return persona;
            }
        }
        return null;
    }

    // ────────────────────────────────────────────────────────────────────────
    // Métodos privados auxiliares
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Mapea un ResultSet a un objeto Persona.
     */
    private Persona mapearPersona(ResultSet rs) throws SQLException {
        Persona p = new Persona();
        p.setIdUsuario(rs.getInt("id_usuario"));
        p.setNombreCompleto(rs.getString("nombre_completo"));
        p.setNombreUsuario(rs.getString("nombre_usuario"));
        p.setEdad(rs.getInt("edad"));
        p.setSexo(rs.getString("sexo"));
        p.setEstatura(rs.getDouble("estatura"));
        p.setPassword(rs.getString("password"));
        Date fecha = rs.getDate("fecha_registro");
        if (fecha != null) {
            p.setFechaRegistro(fecha.toLocalDate());
        }
        return p;
    }

    /**
     * Genera el hash SHA-256 de una cadena de texto.
     *
     * @param texto texto a hashear
     * @return representación hexadecimal del hash
     */
    public static String hashSHA256(String texto) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 no disponible.", e);
        }
    }

    /**
     * Cierra los recursos JDBC de forma segura.
     */
    private void cerrarRecursos(ResultSet rs, PreparedStatement ps, Connection conn) {
        try { if (rs != null) rs.close(); } catch (SQLException ignored) { }
        try { if (ps != null) ps.close(); } catch (SQLException ignored) { }
        ConexionBD.cerrar(conn);
    }
}
