package com.imctracker.servlet;

import com.imctracker.dao.MedicionDAO;
import com.imctracker.modelo.MedicionIMC;
import com.imctracker.util.CalculadoraIMC;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "CalcularIMCServlet", urlPatterns = {"/calcular"})
public class CalcularIMCServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final MedicionDAO medicionDAO = new MedicionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        int idUsuario = (int) session.getAttribute("idUsuario");

        try {
            List<MedicionIMC> historial = medicionDAO.listarPorUsuario(idUsuario);
            request.setAttribute("historial", historial);
        } catch (SQLException e) {
            request.setAttribute("error", "Error al cargar el historial: " + e.getMessage());
        }

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        int idUsuario = (int) session.getAttribute("idUsuario");
        double estatura = (double) session.getAttribute("estatura");

        String pesoStr = request.getParameter("peso");
        double peso;
        try {
            peso = Double.parseDouble(pesoStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Ingrese un valor numérico válido para el peso.");
            cargarHistorial(request, idUsuario);
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
            return;
        }

        if (peso <= 0) {
            request.setAttribute("error", "El peso debe ser un valor positivo mayor a 0.");
            cargarHistorial(request, idUsuario);
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
            return;
        }

        double imc = CalculadoraIMC.calcularIMC(peso, estatura);
        String clasificacion = CalculadoraIMC.clasificarIMC(imc);

        try {
            MedicionIMC medicion = new MedicionIMC(idUsuario, peso, imc, clasificacion);
            medicionDAO.guardar(medicion);

            request.setAttribute("imcActual", imc);
            request.setAttribute("clasificacionActual", clasificacion);
            request.setAttribute("pesoActual", peso);

        } catch (SQLException e) {
            request.setAttribute("error", "Error al guardar la medición: " + e.getMessage());
        }

        cargarHistorial(request, idUsuario);
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }

    private void cargarHistorial(HttpServletRequest request, int idUsuario) {
        try {
            List<MedicionIMC> historial = medicionDAO.listarPorUsuario(idUsuario);
            request.setAttribute("historial", historial);
        } catch (SQLException e) {
            request.setAttribute("errorHistorial", "Error al cargar el historial: " + e.getMessage());
        }
    }
}
