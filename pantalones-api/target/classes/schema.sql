-- src/main/resources/schema.sql
-- 1) Crear base de datos (si no existe) y usarla
CREATE DATABASE IF NOT EXISTS tienda_pantalones_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE tienda_pantalones_db;

-- 2) Tabla categoria
CREATE TABLE IF NOT EXISTS categoria (
                                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                         nombre VARCHAR(100) NOT NULL UNIQUE
    );

-- 3) Tabla pantalon
CREATE TABLE IF NOT EXISTS pantalon (
                                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                        modelo VARCHAR(120) NOT NULL,
    talla VARCHAR(10) NOT NULL,
    color VARCHAR(50) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    codigo_barras VARCHAR(64) NOT NULL UNIQUE,
    marca VARCHAR(100),
    categoria_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_pantalon_categoria FOREIGN KEY (categoria_id) REFERENCES categoria(id)
    );
