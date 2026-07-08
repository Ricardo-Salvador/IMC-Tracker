package com.imctracker.util;

/**
 * Clase utilitaria para el cálculo y clasificación del Índice de Masa Corporal.
 * Fórmula: IMC = peso (kg) / estatura² (m²)
 * Clasificación según la OMS.
 */
public class CalculadoraIMC {

    /**
     * Calcula el IMC a partir del peso en kilogramos y la estatura en metros.
     *
     * @param pesoKg   peso corporal en kilogramos (debe ser > 0)
     * @param estatura estatura en metros (debe ser > 0)
     * @return valor del IMC redondeado a 2 decimales
     * @throws IllegalArgumentException si el peso o la estatura son <= 0
     */
    public static double calcularIMC(double pesoKg, double estatura) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        }
        if (estatura <= 0) {
            throw new IllegalArgumentException("La estatura debe ser mayor a 0.");
        }
        double imc = pesoKg / (estatura * estatura);
        // Redondear a 2 decimales
        return Math.round(imc * 100.0) / 100.0;
    }

    /**
     * Clasifica el IMC según los rangos de la OMS.
     *
     * @param imc valor del IMC calculado
     * @return cadena con la clasificación correspondiente
     */
    public static String clasificarIMC(double imc) {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else if (imc < 35.0) {
            return "Obesidad grado I";
        } else if (imc < 40.0) {
            return "Obesidad grado II";
        } else {
            return "Obesidad grado III";
        }
    }
}
