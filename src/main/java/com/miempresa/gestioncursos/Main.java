package com.miempresa.gestioncursos;

import com.miempresa.gestioncursos.model.DatabaseConnection;
import com.miempresa.gestioncursos.view.MainView;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 INICIANDO SISTEMA DE GESTIÓN DE CURSOS");
        System.out.println("==========================================");

        try {
            // Probar conexión directa
            var connection = DatabaseConnection.getConnection();

            if (connection != null && !connection.isClosed()) {
                System.out.println("🎉 ¡Conexión exitosa! Iniciando aplicación...\n");

                // Iniciar interfaz de usuario
                MainView mainView = new MainView();
                mainView.mostrarMenu();

            } else {
                System.out.println("❌ No se pudo establecer conexión con la base de datos");
                System.out.println("🔧 Verifica que:");
                System.out.println("   - XAMPP esté ejecutándose");
                System.out.println("   - MySQL esté iniciado (puerto 3306)");
                System.out.println("   - La base de datos 'gestion_cursos' exista");
            }

        } catch (Exception e) {
            System.err.println("💥 Error crítico: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection();
            System.out.println("\n👋 Aplicación finalizada");
        }
    }
}