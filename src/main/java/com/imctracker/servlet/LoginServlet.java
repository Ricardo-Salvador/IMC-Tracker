package com.imctracker.servlet;

import com.imctracker.dao.UsuarioDAO;
import com.imctracker.modelo.Persona;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet que gestiona el inicio de sesión de los usuarios.
 * GET  → muestra el formulario de login (login.jsp)
 * POST → valida credenciales y crea la sesión
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Mostrar formulario de login
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        // ── Validaciones básicas ──
        if (usuario == null || usuario.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Debe ingresar usuario y contraseña.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // ── Validar credenciales contra la base de datos ──
        try {
            Persona persona = usuarioDAO.validarCredenciales(usuario.trim(), password);
            if (persona != null) {
                // Crear sesión y almacenar datos del usuario
                HttpSession session = request.getSession(true);
                session.setAttribute("usuario", persona);
                session.setAttribute("idUsuario", persona.getIdUsuario());
                session.setAttribute("nombreUsuario", persona.getNombreUsuario());
                session.setAttribute("nombreCompleto", persona.getNombreCompleto());
                session.setAttribute("estatura", persona.getEstatura());
                // Tiempo máximo de inactividad: 30 minutos
                session.setMaxInactiveInterval(30 * 60);

                // Redirigir a la página de cálculo de IMC
                response.sendRedirect(request.getContextPath() + "/calcular");
            } else {
                request.setAttribute("error", "Usuario o contraseña incorrectos.");
                request.setAttribute("usuario", usuario);
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Error de base de datos: " + e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
