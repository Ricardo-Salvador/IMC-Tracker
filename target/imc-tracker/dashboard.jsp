<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    // Protección de sesión: redirigir si no hay usuario autenticado
    if (session.getAttribute("idUsuario") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IMC Tracker — Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

    <!-- Barra de navegación con saludo y cierre de sesión -->
    <nav class="navbar">
        <div class="logo">
            <a href="${pageContext.request.contextPath}/calcular">&#9878; IMC <span>Tracker</span></a>
        </div>
        <div class="navbar-actions">
            <span>Hola, <strong>${sessionScope.nombreCompleto}</strong></span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger" style="padding:0.4rem 1rem;font-size:0.85rem;">
                Cerrar Sesión
            </a>
        </div>
    </nav>

    <!-- Campo oculto con el ID del usuario para el fetch de JavaScript -->
    <input type="hidden" id="idUsuario" value="${sessionScope.idUsuario}">

    <div class="container container-wide">

        <!-- Saludo principal -->
        <p class="saludo">Hola, ${sessionScope.nombreCompleto} &#128075;</p>
        <p style="color:#666;margin-bottom:1.5rem;">Registra tu peso para calcular tu IMC actual.</p>

        <!-- Sección: Ingresar peso -->
        <div class="card">
            <h3 class="section-title">Calcular IMC</h3>

            <!-- Mensaje de error de validación -->
            <c:if test="${not empty error}">
                <div class="alert alert-error">
                    ${error}
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/calcular" method="POST" style="display:flex;gap:0.75rem;align-items:flex-end;">
                <div class="form-group" style="flex:1;margin-bottom:0;">
                    <label for="pesoKg">Peso (kg)</label>
                    <input type="number" id="pesoKg" name="peso"
                           placeholder="Ej. 72.5"
                           step="0.01" min="0.01" required>
                </div>
                <button type="submit" class="btn btn-primary" style="height:42px;">
                    Calcular
                </button>
            </form>
        </div>

        <!-- Sección: Resultado reciente del cálculo -->
        <c:if test="${not empty imcActual}">
            <c:set var="claseResultado" value="resultado-normal" />
            <c:choose>
                <c:when test="${clasificacionActual == 'Bajo peso'}">
                    <c:set var="claseResultado" value="resultado-bajo-peso" />
                </c:when>
                <c:when test="${clasificacionActual == 'Peso normal'}">
                    <c:set var="claseResultado" value="resultado-normal" />
                </c:when>
                <c:when test="${clasificacionActual == 'Sobrepeso'}">
                    <c:set var="claseResultado" value="resultado-sobrepeso" />
                </c:when>
                <c:when test="${clasificacionActual.contains('Obesidad')}">
                    <c:set var="claseResultado" value="resultado-obesidad" />
                </c:when>
            </c:choose>

            <div class="card resultado-imc ${claseResultado}">
                <h3>Resultado</h3>
                <div class="imc-valor">IMC: ${imcActual}</div>
                <div class="imc-clasificacion">${clasificacionActual}</div>
                <p style="color:#666;margin-top:0.5rem;">Peso registrado: ${pesoActual} kg</p>
            </div>
        </c:if>

        <!-- Sección: Historial de mediciones -->
        <div class="card">
            <h3 class="section-title">Historial de Mediciones</h3>

            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Fecha</th>
                            <th>Peso (kg)</th>
                            <th>IMC</th>
                            <th>Clasificación</th>
                        </tr>
                    </thead>
                    <tbody id="tablaHistorial">
                        <!-- Las filas se cargan dinámicamente con JavaScript -->
                    </tbody>
                </table>
                <!-- Indicador de carga -->
                <div id="spinnerHistorial" class="spinner">Cargando historial...</div>
                <!-- Mensaje cuando no hay datos -->
                <div id="sinDatos" class="spinner" style="display:none;">
                    No hay mediciones registradas aún.
                </div>
            </div>
        </div>

    </div>

    <!-- Pie de página -->
    <footer class="footer">
        &copy; 2026 Ricardo Salvador. Universidad Tecmilenio.
    </footer>

    <!-- JavaScript: Cargar historial vía fetch al servicio REST -->
    <script>
        document.addEventListener("DOMContentLoaded", function () {
            var idUsuario = document.getElementById("idUsuario").value;
            var tbody      = document.getElementById("tablaHistorial");
            var spinner    = document.getElementById("spinnerHistorial");
            var sinDatos   = document.getElementById("sinDatos");

            var url = "${pageContext.request.contextPath}/api/mediciones?idUsuario=" + encodeURIComponent(idUsuario);

            fetch(url)
                .then(function (response) {
                    if (!response.ok) {
                        throw new Error("Error al obtener las mediciones: " + response.status);
                    }
                    return response.json();
                })
                .then(function (mediciones) {
                    spinner.style.display = "none";

                    if (!mediciones || mediciones.length === 0) {
                        sinDatos.style.display = "block";
                        return;
                    }

                    mediciones.forEach(function (m, index) {
                        var fila = document.createElement("tr");

                        var badgeClass = "badge-normal";
                        var clasif = (m.clasificacion || "").toLowerCase();
                        if (clasif.indexOf("bajo") !== -1) {
                            badgeClass = "badge-bajo-peso";
                        } else if (clasif.indexOf("sobrepeso") !== -1) {
                            badgeClass = "badge-sobrepeso";
                        } else if (clasif.indexOf("obesidad") !== -1) {
                            badgeClass = "badge-obesidad";
                        }

                        fila.innerHTML =
                            "<td>" + (index + 1) + "</td>" +
                            "<td>" + escapeHtml(m.fechaMedicion || "") + "</td>" +
                            "<td>" + escapeHtml(String(m.pesoKg)) + "</td>" +
                            "<td>" + escapeHtml(String(m.imc)) + "</td>" +
                            "<td><span class='badge " + badgeClass + "'>" +
                                escapeHtml(m.clasificacion || "") +
                            "</span></td>";

                        tbody.appendChild(fila);
                    });
                })
                .catch(function (err) {
                    spinner.textContent = "Error al cargar el historial.";
                    console.error(err);
                });

            function escapeHtml(text) {
                var div = document.createElement("div");
                div.appendChild(document.createTextNode(text));
                return div.innerHTML;
            }
        });
    </script>

</body>
</html>
