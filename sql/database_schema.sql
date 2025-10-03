-- Crear base de datos
CREATE DATABASE IF NOT EXISTS gestion_cursos;
USE gestion_cursos;

-- Crear tabla Curso
CREATE TABLE IF NOT EXISTS curso (
    ID_curso INT AUTO_INCREMENT PRIMARY KEY,
    Curso VARCHAR(100) NOT NULL,
    Duration VARCHAR(50),
    Horario VARCHAR(100),
    Fecha_fin DATE,
    fecha_fins DATE
);

-- Crear índices para mejorar el rendimiento
CREATE INDEX idx_curso_nombre ON curso(Curso);
CREATE INDEX idx_curso_fecha ON curso(Fecha_fin);
