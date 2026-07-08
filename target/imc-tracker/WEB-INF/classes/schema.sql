-- ============================================================
-- Script de creación de la base de datos IMC Tracker
-- Motor: MySQL 8.x
-- ============================================================

-- Crear la base de datos si no existe
CREATE DATABASE IF NOT EXISTS imc_tracker
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE imc_tracker;

-- ────────────────────────────────────────────────────────────
-- Tabla: usuario
-- Almacena los datos de registro de cada persona.
-- ────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario      INT             AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(150)    NOT NULL,
    nombre_usuario  VARCHAR(50)     NOT NULL UNIQUE,
    edad            INT             NOT NULL,
    sexo            CHAR(1)         NOT NULL COMMENT 'M = Masculino, F = Femenino',
    estatura        DOUBLE          NOT NULL COMMENT 'Estatura en metros (1.0 - 2.5)',
    password        VARCHAR(64)     NOT NULL COMMENT 'Hash SHA-256 de la contraseña',
    fecha_registro  DATE            NOT NULL,

    -- Restricciones de integridad
    CONSTRAINT chk_edad      CHECK (edad >= 15),
    CONSTRAINT chk_estatura  CHECK (estatura >= 1.0 AND estatura <= 2.5),
    CONSTRAINT chk_sexo      CHECK (sexo IN ('M', 'F'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ────────────────────────────────────────────────────────────
-- Tabla: medicion_imc
-- Almacena el historial de mediciones de IMC por usuario.
-- ────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS medicion_imc (
    id_medicion     INT             AUTO_INCREMENT PRIMARY KEY,
    id_usuario      INT             NOT NULL,
    peso_kg         DOUBLE          NOT NULL COMMENT 'Peso en kilogramos',
    imc             DOUBLE          NOT NULL COMMENT 'Índice de Masa Corporal calculado',
    clasificacion   VARCHAR(50)     NOT NULL COMMENT 'Clasificación OMS del IMC',
    fecha_medicion  DATE            NOT NULL,

    -- Clave foránea hacia la tabla usuario
    CONSTRAINT fk_medicion_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
        ON DELETE CASCADE ON UPDATE CASCADE,

    -- Restricción: peso positivo
    CONSTRAINT chk_peso CHECK (peso_kg > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Índice para consultas frecuentes por usuario
CREATE INDEX idx_medicion_usuario ON medicion_imc(id_usuario);
