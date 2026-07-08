<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IMC Tracker — Bienvenido</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <!-- Barra de navegación -->
    <nav class="navbar">
        <div class="logo">
            &#9878; IMC <span>Tracker</span>
        </div>
    </nav>

    <!-- Contenido principal -->
    <div class="container">
        <div class="card">
            <div class="hero">
                <!-- Logo grande -->
                <div class="logo-grande">
                    <span class="icono">&#9878;</span> IMC Tracker
                </div>

                <!-- Descripción breve de la aplicación -->
                <p class="subtitulo">
                    Calcula tu Índice de Masa Corporal, lleva un registro de tus
                    mediciones y monitorea tu progreso de forma sencilla y segura.
                </p>

                <!-- Botones de acción -->
                <div class="btn-group">
                    <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-primary">
                        Iniciar Sesión
                    </a>
                    <a href="${pageContext.request.contextPath}/registro.jsp" class="btn btn-outline">
                        Registrarse
                    </a>
                </div>
            </div>
        </div>
    </div>

    <!-- Pie de página -->
    <footer class="footer">
        &copy; 2026 Ricardo Salvador. Universidad Tecmilenio.
    </footer>

</body>
</html>
