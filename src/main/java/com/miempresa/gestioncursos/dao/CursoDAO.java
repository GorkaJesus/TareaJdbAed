package com.miempresa.gestioncursos.dao;

import com.miempresa.gestioncursos.model.Curso;
import com.miempresa.gestioncursos.model.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    // CREATE - Insertar nuevo curso
    // CREATE - Insertar nuevo curso
    public boolean insertarCurso(Curso curso) {
        String sql = "INSERT INTO curso (Curso, Duration, Horario, Fecha_fin, fecha_fins) VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Obtener conexión fresca
            conn = DatabaseConnection.getConnection();
            if (conn == null || conn.isClosed()) {
                System.err.println("❌ No hay conexión disponible");
                return false;
            }

            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, curso.getNombreCurso());
            pstmt.setString(2, curso.getDuration());
            pstmt.setString(3, curso.getHorario());
            pstmt.setDate(4, Date.valueOf(curso.getFechaFin()));
            pstmt.setDate(5, Date.valueOf(curso.getFechaFins()));

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("✅ Curso insertado en la base de datos");
                return true;
            } else {
                System.err.println("❌ No se insertó ningún registro");
                return false;
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al insertar curso: " + e.getMessage());

            // Si es error de conexión, intentar reconectar
            if (e.getMessage().contains("closed") || e.getMessage().contains("Connection")) {
                System.out.println("🔄 Intentando reconectar...");
                DatabaseConnection.closeConnection(); // Cerrar conexión vieja
                try {
                    conn = DatabaseConnection.getConnection(); // Nueva conexión
                    if (conn != null) {
                        System.out.println("✅ Reconexión exitosa");
                    }
                } catch (Exception ex) {
                    System.err.println("❌ No se pudo reconectar: " + ex.getMessage());
                }
            }
            return false;
        } finally {
            // NO cerrar la conexión aquí, solo el PreparedStatement
            try {
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar statement: " + e.getMessage());
            }
        }
    }

    // READ - Obtener todos los cursos
    public List<Curso> obtenerTodosLosCursos() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso ORDER BY ID_curso";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Curso curso = new Curso(
                        rs.getInt("ID_curso"),
                        rs.getString("Curso"),
                        rs.getString("Duration"),
                        rs.getString("Horario"),
                        rs.getDate("Fecha_fin").toLocalDate(),
                        rs.getDate("fecha_fins").toLocalDate()
                );
                cursos.add(curso);
            }
            System.out.println("✅ Se encontraron " + cursos.size() + " cursos");

        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos: " + e.getMessage());
        }

        return cursos;
    }

    // READ - Obtener curso por ID
    public Curso obtenerCursoPorId(int id) {
        String sql = "SELECT * FROM curso WHERE ID_curso = ?";
        Curso curso = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                curso = new Curso(
                        rs.getInt("ID_curso"),
                        rs.getString("Curso"),
                        rs.getString("Duration"),
                        rs.getString("Horario"),
                        rs.getDate("Fecha_fin").toLocalDate(),
                        rs.getDate("fecha_fins").toLocalDate()
                );
                System.out.println("✅ Curso encontrado: " + curso.getNombreCurso());
            } else {
                System.out.println("⚠️  No se encontró curso con ID: " + id);
            }

            rs.close();
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener curso por ID: " + e.getMessage());
        }

        return curso;
    }

    // UPDATE - Actualizar curso
    public boolean actualizarCurso(Curso curso) {
        String sql = "UPDATE curso SET Curso = ?, Duration = ?, Horario = ?, Fecha_fin = ?, fecha_fins = ? WHERE ID_curso = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, curso.getNombreCurso());
            pstmt.setString(2, curso.getDuration());
            pstmt.setString(3, curso.getHorario());
            pstmt.setDate(4, Date.valueOf(curso.getFechaFin()));
            pstmt.setDate(5, Date.valueOf(curso.getFechaFins()));
            pstmt.setInt(6, curso.getIdCurso());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar curso: " + e.getMessage());
            return false;
        }
    }

    // DELETE - Eliminar curso
    public boolean eliminarCurso(int id) {
        String sql = "DELETE FROM curso WHERE ID_curso = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar curso: " + e.getMessage());
            return false;
        }
    }
}