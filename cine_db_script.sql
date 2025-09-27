-- Crear base de datos
CREATE DATABASE IF NOT EXISTS Cine_DB CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE Cine_DB;

-- Crear tabla Cartelera
DROP TABLE IF EXISTS Cartelera;
CREATE TABLE Cartelera (
  id INT AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(150) NOT NULL,
  director VARCHAR(50),
  anio INT NOT NULL,
  duracion_min INT,
  genero VARCHAR(30) NOT NULL,
  creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Agregar algunos géneros de ejemplo (no es necesario en tabla; la UI tendrá la lista)
-- Opcional: Insertar ejemplos
INSERT INTO Cartelera (titulo, director, anio, duracion_min, genero)
VALUES
('La Gran Comedia', 'Juan Pérez', 2021, 95, 'Comedia'),
('Acción Extrema', 'María Díaz', 2023, 125, 'Acción'),
('Drama Familiar', 'Luis Gómez', 2019, 110, 'Drama'),
('Dragon Ball Z', 'Carlos Guzman', 2022, 100, 'anime');