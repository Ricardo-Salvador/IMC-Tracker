package com.imctracker.modelo;

import java.time.LocalDate;

/**
 * Modelo que representa una medición de IMC realizada por un usuario.
 * Almacena el peso, el valor de IMC calculado, la clasificación y la fecha.
 */
public class MedicionIMC {

    private int idMedicion;
    private int idUsuario;
    private double pesoKg;
    private double imc;
    private String clasificacion;
    private LocalDate fechaMedicion;

    // ── Constructor vacío ──
    public MedicionIMC() {
    }

    // ── Constructor para nueva medición (sin id ni fecha) ──
    public MedicionIMC(int idUsuario, double pesoKg, double imc, String clasificacion) {
        this.idUsuario = idUsuario;
        this.pesoKg = pesoKg;
        this.imc = imc;
        this.clasificacion = clasificacion;
    }

    // ── Getters y Setters ──

    public int getIdMedicion() {
        return idMedicion;
    }

    public void setIdMedicion(int idMedicion) {
        this.idMedicion = idMedicion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public LocalDate getFechaMedicion() {
        return fechaMedicion;
    }

    public void setFechaMedicion(LocalDate fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }

    @Override
    public String toString() {
        return "MedicionIMC{" +
                "idMedicion=" + idMedicion +
                ", idUsuario=" + idUsuario +
                ", pesoKg=" + pesoKg +
                ", imc=" + imc +
                ", clasificacion='" + clasificacion + '\'' +
                ", fechaMedicion=" + fechaMedicion +
                '}';
    }
}
