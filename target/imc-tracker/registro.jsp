<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IMC Tracker — Registro</title>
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
                <h2>Crear Cuenta</h2>
                <p>Completa tus datos para registrarte</p>
            </div>

            <!-- Mensajes de error (List<String> en atributo "errores") -->
            <c:if test="${not empty errores}">
                <div class="alert alert-error">
                    <strong>Se encontraron errores:</strong>
                    <ul>
                        <c:forEach var="err" items="${errores}">
                            <li>${err}</li>
                        </c:forEach>
                    </ul>
                </div>
            </c:if>

            <!-- Mensaje de éxito (atributo "exito") -->
            <c:if test="${not empty exito}">
                <div class="alert alert-success">
                    ${exito}
                </div>
            </c:if>

            <!-- Formulario de registro -->
            <form action="${pageContext.request.contextPath}/registro" method="POST">

                <!-- Nombre completo -->
                <div class="form-group">
                    <label for="nombreCompleto">Nombre completo</label>
                    <input type="text" id="nombreCompleto" name="nombre"
                           placeholder="Ej. María García López"
                           value="${param.nombre}" required>
                </div>

                <!-- Nombre de usuario -->
                <div class="form-group">
                    <label for="nombreUsuario">Nombre de usuario</label>
                    <input type="text" id="nombreUsuario" name="usuario"
                           placeholder="Ej. maria_garcia"
                           value="${param.usuario}" required>
                </div>

                <!-- Edad -->
                <div class="form-group">
                    <label for="edad">Edad</label>
                    <input type="number" id="edad" name="edad"
                           placeholder="Ej. 25"
                           value="${param.edad}" min="15" required>
                </div>

                <!-- Sexo (radio buttons) -->
                <div class="form-group">
                    <label>Sexo</label>
                    <div class="radio-group">
                        <label>
                            <input type="radio" name="sexo" value="M"
                                   <c:if test="${param.sexo == 'M'}">checked</c:if> required>
                            Masculino
                        </label>
                        <label>
                            <input type="radio" name="sexo" value="F"
                                   <c:if test="${param.sexo == 'F'}">checked</c:if>>
                            Femenino
                        </label>
                        <label>
                            <input type="radio" name="sexo" value="O"
                                   <c:if test="${param.sexo == 'O'}">checked</c:if>>
                            Otro
                        </label>
                    </div>
                </div>

                <!-- Estatura en metros -->
                <div class="form-group">
                    <label for="estatura">Estatura (metros)</label>
                    <input type="number" id="estatura" name="estatura"
                           placeholder="Ej. 1.70"
                           value="${param.estatura}"
                           min="1.0" max="2.5" step="0.01" required>
                </div>

                <!-- Contraseña -->
                <div class="form-group">
                    <label for="contrasena">Contraseña</label>
                    <input type="password" id="contrasena" name="password"
                           placeholder="Mínimo 6 caracteres" required>
                </div>

                <!-- Botón de envío -->
                <button type="submit" class="btn btn-success btn-block">
                    Registrarse
                </button>
            </form>

            <!-- Enlace a inicio de sesión -->
            <p class="link-secundario">
                ¿Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login.jsp">Inicia sesión</a>
            </p>
        </div>
    </div>

    <!-- Pie de página -->
    <footer class="footer">
        &copy; 2026 Ricardo Salvador. Universidad Tecmilenio.
    </footer>

</body>
</html>

