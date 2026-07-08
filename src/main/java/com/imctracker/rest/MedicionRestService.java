package com.imctracker.rest;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.imctracker.dao.MedicionDAO;
import com.imctracker.modelo.MedicionIMC;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

/**
 * Servicio REST que expone el historial de mediciones de IMC en formato JSON.
 *
 * Endpoint: GET /api/mediciones?idUsuario=X
 *
 * Respuesta exitosa (HTTP 200):
 *   [
 *     {
 *       "idMedicion": 1,
 *       "idUsuario": 5,
 *       "pesoKg": 75.0,
 *       "imc": 24.22,
 *       "clasificacion": "Peso normal",
 *       "fechaMedicion": "2026-07-07"
 *     },
 *     ...
 *   ]
 *
 * Errores:
 *   HTTP 400 → parámetro idUsuario faltante o inválido
 *   HTTP 500 → error interno de base de datos
 */
@WebServlet(name = "MedicionRestService", urlPatterns = {"/api/mediciones"})
public class MedicionRestService extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final MedicionDAO medicionDAO = new MedicionDAO();

    /**
     * Adaptador de Gson para serializar LocalDate como cadena "yyyy-MM-dd".
     */
    private static class LocalDateAdapter implements JsonSerializer<LocalDate> {
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        @Override
        public JsonElement serialize(LocalDate src, Type typeOfSrc,
                                     JsonSerializationContext context) {
            return new JsonPrimitive(src.format(FORMATTER));
        }
    }

    // Instancia de Gson con el adaptador de LocalDate
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .setPrettyPrinting()
            .create();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configurar respuesta como JSON con codificación UTF-8
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Permitir CORS para consumo desde JavaScript del frontend
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET");

        PrintWriter out = response.getWriter();

        // ── Obtener y validar el parámetro idUsuario ──
        String idUsuarioStr = request.getParameter("idUsuario");
        if (idUsuarioStr == null || idUsuarioStr.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print(gson.toJson(Collections.singletonMap("error",
                    "El parámetro 'idUsuario' es obligatorio.")));
            out.flush();
            return;
        }

        int idUsuario;
        try {
            idUsuario = Integer.parseInt(idUsuarioStr.trim());
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print(gson.toJson(Collections.singletonMap("error",
                    "El parámetro 'idUsuario' debe ser un número entero válido.")));
            out.flush();
            return;
        }

        // ── Consultar las mediciones ──
        try {
            List<MedicionIMC> mediciones = medicionDAO.listarPorUsuario(idUsuario);
            response.setStatus(HttpServletResponse.SC_OK);
            out.print(gson.toJson(mediciones));
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print(gson.toJson(Collections.singletonMap("error",
                    "Error al consultar las mediciones: " + e.getMessage())));
        }

        out.flush();
    }
}
