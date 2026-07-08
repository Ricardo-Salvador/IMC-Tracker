package com.imctracker.filtro;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtro de autenticación que protege las rutas /calcular y /historial.
 * Si el usuario no tiene una sesión activa, se redirige al formulario de login.
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/calcular", "/historial"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Sin configuración adicional requerida
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // Verificar si existe una sesión activa con un usuario autenticado
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("usuario") == null) {
            // No hay sesión activa → redirigir al login
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            // Sesión válida → continuar con la cadena de filtros/servlet
            chain.doFilter(request, response);
        }
    }

    @Override
    public void destroy() {
        // Sin limpieza requerida
    }
}
