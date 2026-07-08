<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IMC Tracker — Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <!-- Barra de navegación -->
    <nav class="navbar">
        <div class="logo">
            <a href="${pageContext.request.contextPath}/">&#9878; IMC <span>Tracker</span></a>
        </div>
    </nav>

    <!-- Contenido de error -->
    <div class="container">
        <div class="card">
            <div class="error-page">
                <!-- Código de error -->
                <div class="error-code">
                    <c:choose>
                        <c:when test="${not empty codigoError}">${codigoError}</c:when>
                        <c:otherwise>Error</c:otherwise>
                    </c:choose>
                </div>

                <!-- Mensaje descriptivo -->
                <p class="error-message">
                    <c:choose>
                        <c:when test="${not empty mensajeError}">
                            ${mensajeError}
                        </c:when>
                        <c:otherwise>
                            Ha ocurrido un error inesperado. Por favor, inténtalo de nuevo más tarde.
                        </c:otherwise>
                    </c:choose>
                </p>

                <!-- Enlace para volver al inicio -->
                <a href="${pageContext.request.contextPath}/" class="btn btn-primary">
                    Volver al Inicio
                </a>
            </div>
        </div>
    </div>

    <!-- Pie de página -->
    <footer class="footer">
        &copy; 2026 Ricardo Salvador. Universidad Tecmilenio.
    </footer>

</body>
</html>
