package com.miempresa.gestioncursos.controller;

import com.miempresa.gestioncursos.dao.CursoDAO;
import com.miempresa.gestioncursos.model.Curso;
import java.time.LocalDate;
import java.util.List;

public class CursoController {
    private CursoDAO cursoDAO;

    public CursoController() {
        this.cursoDAO = new CursoDAO();
        System.out.println("✅ Controlador de cursos inicializado");
    }

    // CREATE - Agregar nuevo curso
    public boolean agregarCurso(String nombre, String duracion, String horario,
                                LocalDate fechaFin, LocalDate fechaFins) {
        try {
            System.out.println("📝 Intentando agregar curso: " + nombre);

            if (nombre == null || nombre.trim().isEmpty()) {
                System.err.println("❌ El nombre del curso no puede estar vacío");
                return false;
            }

            Curso curso = new Curso(nombre, duracion, horario, fechaFin, fechaFins);
            boolean resultado = cursoDAO.insertarCurso(curso);

            if (resultado) {
                System.out.println("✅ Curso '" + nombre + "' agregado exitosamente");
            } else {
                System.err.println("❌ No se pudo agregar el curso '" + nombre + "'");
            }

            return resultado;

        } catch (Exception e) {
            System.err.println("💥 Error inesperado al agregar curso: " + e.getMessage());
            return false;
        }
    }

    // READ - Obtener todos los cursos
    public List<Curso> obtenerTodosLosCursos() {
        try {
            System.out.println("📋 Solicitando lista completa de cursos...");
            List<Curso> cursos = cursoDAO.obtenerTodosLosCursos();
            System.out.println("✅ Se obtuvieron " + cursos.size() + " cursos");
            return cursos;

        } catch (Exception e) {
            System.err.println("💥 Error al obtener cursos: " + e.getMessage());
            return List.of(); // Retorna lista vacía en caso de error
        }
    }

    // READ - Obtener curso por ID
    public Curso obtenerCursoPorId(int id) {
        try {
            System.out.println("🔍 Buscando curso con ID: " + id);

            if (id <= 0) {
                System.err.println("❌ ID de curso inválido: " + id);
                return null;
            }

            Curso curso = cursoDAO.obtenerCursoPorId(id);

            if (curso != null) {
                System.out.println("✅ Curso encontrado: " + curso.getNombreCurso());
            } else {
                System.out.println("⚠️  No se encontró curso con ID: " + id);
            }

            return curso;

        } catch (Exception e) {
            System.err.println("💥 Error al buscar curso por ID: " + e.getMessage());
            return null;
        }
    }

    // UPDATE - Actualizar curso
    public boolean actualizarCurso(int id, String nombre, String duracion, String horario,
                                   LocalDate fechaFin, LocalDate fechaFins) {
        try {
            System.out.println("✏️  Intentando actualizar curso ID: " + id);

            // Validaciones
            if (id <= 0) {
                System.err.println("❌ ID de curso inválido: " + id);
                return false;
            }

            if (nombre == null || nombre.trim().isEmpty()) {
                System.err.println("❌ El nombre del curso no puede estar vacío");
                return false;
            }

            // Verificar que el curso existe
            Curso cursoExistente = cursoDAO.obtenerCursoPorId(id);
            if (cursoExistente == null) {
                System.err.println("❌ No existe un curso con ID: " + id);
                return false;
            }

            System.out.println("📝 Actualizando: " + cursoExistente.getNombreCurso() + " → " + nombre);

            Curso cursoActualizado = new Curso(id, nombre, duracion, horario, fechaFin, fechaFins);
            boolean resultado = cursoDAO.actualizarCurso(cursoActualizado);

            if (resultado) {
                System.out.println("✅ Curso ID " + id + " actualizado exitosamente");
            } else {
                System.err.println("❌ No se pudo actualizar el curso ID: " + id);
            }

            return resultado;

        } catch (Exception e) {
            System.err.println("💥 Error inesperado al actualizar curso: " + e.getMessage());
            return false;
        }
    }

    // DELETE - Eliminar curso
    public boolean eliminarCurso(int id) {
        try {
            System.out.println("🗑️  Intentando eliminar curso ID: " + id);

            if (id <= 0) {
                System.err.println("❌ ID de curso inválido: " + id);
                return false;
            }

            // Verificar que el curso existe
            Curso curso = cursoDAO.obtenerCursoPorId(id);
            if (curso == null) {
                System.err.println("❌ No existe un curso con ID: " + id);
                return false;
            }

            System.out.println("⚠️  Curso a eliminar: " + curso.getNombreCurso());

            boolean resultado = cursoDAO.eliminarCurso(id);

            if (resultado) {
                System.out.println("✅ Curso ID " + id + " eliminado exitosamente");
            } else {
                System.err.println("❌ No se pudo eliminar el curso ID: " + id);
            }

            return resultado;

        } catch (Exception e) {
            System.err.println("💥 Error inesperado al eliminar curso: " + e.getMessage());
            return false;
        }
    }

    // MÉTODO EXTRA: Verificar estado del sistema
    public void verificarEstado() {
        try {
            List<Curso> cursos = obtenerTodosLosCursos();
            System.out.println("📊 ESTADO DEL SISTEMA:");
            System.out.println("   • Total de cursos: " + cursos.size());
            System.out.println("   • Controlador: ✅ OPERATIVO");
            System.out.println("   • DAO: ✅ OPERATIVO");
        } catch (Exception e) {
            System.err.println("📊 ESTADO DEL SISTEMA: ❌ CON PROBLEMAS");
            System.err.println("   • Error: " + e.getMessage());
        }
    }
}