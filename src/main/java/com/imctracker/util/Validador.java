package com.imctracker.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase utilitaria para validar los datos del formulario de registro.
 * Retorna una lista de mensajes de error; si la lista está vacía, los datos son válidos.
 */
public class Validador {

    /**
     * Valida todos los campos del formulario de registro de usuario.
     *
     * @param nombre   nombre completo del usuario
     * @param usuario  nombre de usuario (login)
     * @param edad     edad del usuario (mínimo 15 años)
     * @param sexo     sexo ("M" o "F")
     * @param estatura estatura en metros (entre 1.0 y 2.5)
     * @param password contraseña (mínimo 6 caracteres)
     * @return lista de mensajes de error; vacía si todo es válido
     */
    public static List<String> validarRegistro(String nombre, String usuario,
                                                int edad, String sexo,
                                                double estatura, String password) {
        List<String> errores = new ArrayList<>();

        // ── Nombre completo ──
        if (nombre == null || nombre.trim().isEmpty()) {
            errores.add("El nombre completo es obligatorio.");
        }

        // ── Nombre de usuario ──
        if (usuario == null || usuario.trim().isEmpty()) {
            errores.add("El nombre de usuario es obligatorio.");
        } else if (usuario.trim().length() < 4) {
            errores.add("El nombre de usuario debe tener al menos 4 caracteres.");
        }

        // ── Edad mínima 15 años ──
        if (edad < 15) {
            errores.add("La edad mínima permitida es 15 años.");
        }

        // ── Sexo ──
        if (sexo == null || (!"M".equalsIgnoreCase(sexo) && !"F".equalsIgnoreCase(sexo))) {
            errores.add("El sexo debe ser 'M' (Masculino) o 'F' (Femenino).");
        }

        // ── Estatura entre 1.0 y 2.5 metros ──
        if (estatura < 1.0 || estatura > 2.5) {
            errores.add("La estatura debe estar entre 1.0 m y 2.5 m.");
        }

        // ── Contraseña ──
        if (password == null || password.length() < 6) {
            errores.add("La contraseña debe tener al menos 6 caracteres.");
        }

        return errores;
    }
}
