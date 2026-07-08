-- =============================================================================
-- imc_tracker.sql
-- Script de creación de la base de datos para la aplicación IMC Tracker
-- Motor: MySQL 8.x | Codificación: UTF-8 (utf8mb4)
-- =============================================================================

-- -----------------------------------------------------------------------------
-- 1. Crear la base de datos con soporte completo para caracteres Unicode
-- -----------------------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS imc_tracker
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE imc_tracker;

-- -----------------------------------------------------------------------------
-- 2. Tabla: usuario
--    Almacena la información de registro de cada usuario del sistema.
--    - La edad mínima permitida es 15 años.
--    - La estatura se registra en metros (rango válido: 1.00 a 2.50).
--    - El nombre de usuario es único para evitar duplicados en el login.
--    - La contraseña se almacena como hash SHA-256 (64 caracteres hexadecimales).
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario      INT             PRIMARY KEY AUTO_INCREMENT,
    nombre_completo VARCHAR(100)    NOT NULL,
    nombre_usuario  VARCHAR(50)     NOT NULL UNIQUE,
    edad            TINYINT         NOT NULL CHECK (edad >= 15),
    sexo            ENUM('M','F','O') NOT NULL,
    estatura_m      DECIMAL(4,2)    NOT NULL CHECK (estatura_m >= 1.0 AND estatura_m <= 2.5),
    password        VARCHAR(64)     NOT NULL,
    fecha_registro  DATE            NOT NULL
);

-- -----------------------------------------------------------------------------
-- 3. Tabla: medicion_imc
--    Registra cada medición de IMC realizada por un usuario.
--    - El peso se almacena en kilogramos y debe ser mayor a 0.
--    - El IMC se calcula como peso_kg / (estatura_m ^ 2) y debe ser mayor a 0.
--    - La clasificación indica la categoría según la OMS
--      (Bajo peso, Normal, Sobrepeso, Obesidad I, II, III).
--    - Si se elimina un usuario, se eliminan en cascada todas sus mediciones.
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS medicion_imc (
    id_medicion     INT             PRIMARY KEY AUTO_INCREMENT,
    id_usuario      INT             NOT NULL,
    peso_kg         DECIMAL(5,2)    NOT NULL CHECK (peso_kg > 0),
    imc             DECIMAL(5,2)    NOT NULL CHECK (imc > 0),
    clasificacion   VARCHAR(30)     NOT NULL,
    fecha_medicion  DATE            NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) ON DELETE CASCADE
);

-- -----------------------------------------------------------------------------
-- 4. Índice para optimizar consultas de mediciones por usuario
--    Acelera las búsquedas del historial de mediciones de un usuario específico.
-- -----------------------------------------------------------------------------
CREATE INDEX idx_medicion_usuario ON medicion_imc(id_usuario);
