package com.imctracker.servlet;

import com.imctracker.dao.UsuarioDAO;
import com.imctracker.modelo.Persona;
import com.imctracker.util.Validador;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Servlet que gestiona el registro de nuevos usuarios.
 * GET  → muestra el formulario de registro (registro.jsp)
 * POST → procesa el formulario, valida datos y registra al usuario
 */
@WebServlet(name = "RegistroServlet", urlPatterns = {"/registro"})
public class RegistroServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Mostrar formulario de registro
        request.getRequestDispatcher("/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // ── Recoger parámetros del formulario ──
        String nombre = request.getParameter("nombre");
        String usuario = request.getParameter("usuario");
        String sexo = request.getParameter("sexo");
        String password = request.getParameter("password");

        // Parsear edad y estatura con manejo de errores
        int edad = 0;
        double estatura = 0.0;
        try {
            edad = Integer.parseInt(request.getParameter("edad"));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "La edad debe ser un número entero válido.");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }
        try {
            estatura = Double.parseDouble(request.getParameter("estatura"));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "La estatura debe ser un número válido (ej: 1.75).");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        // ── Validar datos con la clase Validador ──
        List<String> errores = Validador.validarRegistro(nombre, usuario, edad, sexo, estatura, password);

        // ── Verificar que el nombre de usuario no exista ──
        try {
            if (usuarioDAO.buscarPorUsuario(usuario) != null) {
                errores.add("El nombre de usuario '" + usuario + "' ya está registrado.");
            }
        } catch (SQLException e) {
            errores.add("Error al verificar disponibilidad del usuario: " + e.getMessage());
        }

        // Si hay errores, regresar al formulario con los mensajes
        if (!errores.isEmpty()) {
            request.setAttribute("errores", errores);
            // Preservar los datos ingresados para no perderlos
            request.setAttribute("nombre", nombre);
            request.setAttribute("usuario", usuario);
            request.setAttribute("edad", edad);
            request.setAttribute("sexo", sexo);
            request.setAttribute("estatura", estatura);
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        // ── Registrar al usuario ──
        try {
            Persona persona = new Persona(nombre, usuario, edad, sexo, estatura, password);
            boolean registrado = usuarioDAO.registrar(persona);
            if (registrado) {
                request.setAttribute("mensaje", "¡Registro exitoso! Ahora puede iniciar sesión.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "No se pudo completar el registro. Intente nuevamente.");
                request.getRequestDispatcher("/registro.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Error de base de datos: " + e.getMessage());
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
        }
    }
}
