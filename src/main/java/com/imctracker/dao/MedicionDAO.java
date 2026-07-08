package com.imctracker.dao;

import com.imctracker.modelo.MedicionIMC;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la tabla 'medicion_imc'.
 * Gestiona el almacenamiento y consulta del historial de mediciones de IMC.
 */
public class MedicionDAO {

    // ── SQL ──
    private static final String SQL_INSERT =
            "INSERT INTO medicion_imc (id_usuario, peso_kg, imc, clasificacion, fecha_medicion) "
                    + "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_LISTAR_POR_USUARIO =
            "SELECT * FROM medicion_imc WHERE id_usuario = ? ORDER BY fecha_medicion DESC";

    // ────────────────────────────────────────────────────────────────────────
    // Métodos públicos
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Guarda una nueva medición de IMC en la base de datos.
     *
     * @param medicion objeto MedicionIMC con los datos calculados
     * @return true si la inserción fue exitosa
     * @throws SQLException si ocurre un error de base de datos
     */
    public boolean guardar(MedicionIMC medicion) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionBD.getConnection();
            ps = conn.prepareStatement(SQL_INSERT);
            ps.setInt(1, medicion.getIdUsuario());
            ps.setDouble(2, medicion.getPesoKg());
            ps.setDouble(3, medicion.getImc());
            ps.setString(4, medicion.getClasificacion());
            ps.setDate(5, Date.valueOf(LocalDate.now()));
            return ps.executeUpdate() > 0;
        } finally {
            cerrarRecursos(null, ps, conn);
        }
    }

    /**
     * Lista todas las mediciones de IMC de un usuario, ordenadas por fecha descendente.
     *
     * @param idUsuario identificador del usuario
     * @return lista de objetos MedicionIMC (puede estar vacía)
     * @throws SQLException si ocurre un error de base de datos
     */
    public List<MedicionIMC> listarPorUsuario(int idUsuario) throws SQLException {
        List<MedicionIMC> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionBD.getConnection();
            ps = conn.prepareStatement(SQL_LISTAR_POR_USUARIO);
            ps.setInt(1, idUsuario);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearMedicion(rs));
            }
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
        return lista;
    }

    // ────────────────────────────────────────────────────────────────────────
    // Métodos privados auxiliares
    // ────────────────────────────────────────────────────────────────────────

    /**
     * Mapea un ResultSet a un objeto MedicionIMC.
     */
    private MedicionIMC mapearMedicion(ResultSet rs) throws SQLException {
        MedicionIMC m = new MedicionIMC();
        m.setIdMedicion(rs.getInt("id_medicion"));
        m.setIdUsuario(rs.getInt("id_usuario"));
        m.setPesoKg(rs.getDouble("peso_kg"));
        m.setImc(rs.getDouble("imc"));
        m.setClasificacion(rs.getString("clasificacion"));
        Date fecha = rs.getDate("fecha_medicion");
        if (fecha != null) {
            m.setFechaMedicion(fecha.toLocalDate());
        }
        return m;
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
