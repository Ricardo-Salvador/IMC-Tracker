<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IMC Tracker — Iniciar Sesión</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <!-- Barra de navegación -->
    <nav class="navbar">
        <div class="logo">
            <a href="${pageContext.request.contextPath}/">&#9878; IMC <span>Tracker</span></a>
        </div>
    </nav>

    <!-- Contenido principal -->
    <div class="container">
        <div class="card">
            <div class="card-header">
                <h2>Iniciar Sesión</h2>
                <p>Ingresa tus credenciales para continuar</p>
            </div>

            <!-- Mensaje de éxito desde registro -->
            <c:if test="${not empty mensaje}">
                <div class="alert alert-success">
                    ${mensaje}
                </div>
            </c:if>

            <!-- Mensaje de error (atributo "error" en request) -->
            <c:if test="${not empty error}">
                <div class="alert alert-error">
                    ${error}
                </div>
            </c:if>

            <!-- Formulario de login -->
            <form action="${pageContext.request.contextPath}/login" method="POST">

                <!-- Nombre de usuario -->
                <div class="form-group">
                    <label for="nombreUsuario">Nombre de usuario</label>
                    <input type="text" id="nombreUsuario" name="usuario"
                           placeholder="Tu nombre de usuario"
                           value="${param.usuario}" required>
                </div>

                <!-- Contraseña -->
                <div class="form-group">
                    <label for="contrasena">Contraseña</label>
                    <input type="password" id="contrasena" name="password"
                           placeholder="Tu contraseña" required>
                </div>

                <!-- Botón de envío -->
                <button type="submit" class="btn btn-primary btn-block">
                    Iniciar Sesión
                </button>
            </form>

            <!-- Enlace a registro -->
            <p class="link-secundario">
                ¿No tienes cuenta?
                <a href="${pageContext.request.contextPath}/registro.jsp">Regístrate aquí</a>
            </p>
        </div>
    </div>

    <!-- Pie de página -->
    <footer class="footer">
        &copy; 2026 Ricardo Salvador. Universidad Tecmilenio.
    </footer>

</body>
</html>

