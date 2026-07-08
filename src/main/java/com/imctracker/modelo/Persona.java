package com.imctracker.modelo;

import java.time.LocalDate;

/**
 * Modelo que representa a un usuario registrado en el sistema.
 * Contiene los datos personales y credenciales de acceso.
 */
public class Persona {

    private int idUsuario;
    private String nombreCompleto;
    private String nombreUsuario;
    private int edad;
    private String sexo;          // "M" o "F"
    private double estatura;      // en metros (1.0 – 2.5)
    private String password;      // hash SHA-256
    private LocalDate fechaRegistro;

    // ── Constructor vacío ──
    public Persona() {
    }

    // ── Constructor completo (sin id ni fecha, para registro) ──
    public Persona(String nombreCompleto, String nombreUsuario, int edad,
                   String sexo, double estatura, String password) {
        this.nombreCompleto = nombreCompleto;
        this.nombreUsuario = nombreUsuario;
        this.edad = edad;
        this.sexo = sexo;
        this.estatura = estatura;
        this.password = password;
    }

    // ── Getters y Setters ──

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "idUsuario=" + idUsuario +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", edad=" + edad +
                ", sexo='" + sexo + '\'' +
                ", estatura=" + estatura +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}
