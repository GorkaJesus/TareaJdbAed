package com.miempresa.gestioncursos.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // CONEXIÓN DIRECTA - SIN PROPERTIES
                String url = "jdbc:mariadb://localhost:3306/gestion_cursos";
                String user = "root";
                String password = "";  // Si tienes contraseña, ponla aquí

                System.out.println("🔧 Conectando a: " + url);

                connection = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Conexión establecida con MariaDB");
            }
            return connection;

        } catch (SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
            System.err.println("⚠️  Verifica que:");
            System.err.println("   - XAMPP esté ejecutándose");
            System.err.println("   - MySQL esté iniciado");
            System.err.println("   - La BD 'gestion_cursos' exista");
            return null;
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
                System.out.println("🔌 Conexión cerrada");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }

    // Nuevo método para verificar conexión
    public static boolean isConnectionValid() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }
}