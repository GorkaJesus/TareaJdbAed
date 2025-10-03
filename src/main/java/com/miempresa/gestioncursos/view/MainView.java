package com.miempresa.gestioncursos.view;

import com.miempresa.gestioncursos.controller.CursoController;
import com.miempresa.gestioncursos.model.Curso;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MainView {
    private CursoController controller;
    private Scanner scanner;

    public MainView() {
        this.controller = new CursoController();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("       SISTEMA DE GESTIÓN DE CURSOS");
            System.out.println("=".repeat(50));
            System.out.println("1. 📋 Listar todos los cursos");
            System.out.println("2. ➕ Agregar nuevo curso");
            System.out.println("3. 🔍 Buscar curso por ID");
            System.out.println("4. ✏️  Actualizar curso");
            System.out.println("5. 🗑️  Eliminar curso");
            System.out.println("6. 📊 Verificar estado del sistema");
            System.out.println("7. ❌ Salir");
            System.out.println("=".repeat(50));
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1 -> listarCursos();
                    case 2 -> agregarCurso();
                    case 3 -> buscarCursoPorId();
                    case 4 -> actualizarCurso();
                    case 5 -> eliminarCurso();
                    case 6 -> controller.verificarEstado();
                    case 7 -> System.out.println("👋 ¡Hasta luego!");
                    default -> System.out.println("❌ Opción no válida. Intente nuevamente.");
                }
            } catch (Exception e) {
                System.err.println("❌ Error: Ingrese un número válido");
                scanner.nextLine(); // Limpiar buffer en caso de error
                opcion = 0;
            }
        } while (opcion != 7);
    }

    private void listarCursos() {
        System.out.println("\n--- 📋 LISTA DE CURSOS ---");
        List<Curso> cursos = controller.obtenerTodosLosCursos();

        if (cursos.isEmpty()) {
            System.out.println("ℹ️  No hay cursos registrados en el sistema.");
        } else {
            System.out.println("📚 Cursos encontrados (" + cursos.size() + "):");
            for (int i = 0; i < cursos.size(); i++) {
                Curso curso = cursos.get(i);
                System.out.println((i + 1) + ". " + curso);
            }
        }
    }

    private void agregarCurso() {
        System.out.println("\n--- ➕ AGREGAR NUEVO CURSO ---");

        try {
            System.out.print("📝 Nombre del curso: ");
            String nombre = scanner.nextLine();

            if (nombre.trim().isEmpty()) {
                System.err.println("❌ El nombre no puede estar vacío");
                return;
            }

            System.out.print("⏱️  Duración: ");
            String duracion = scanner.nextLine();

            System.out.print("🕐 Horario: ");
            String horario = scanner.nextLine();

            // MEJOR MANEJO DE FECHAS
            LocalDate fechaFin = null;
            LocalDate fechaFins = null;

            while (fechaFin == null) {
                try {
                    System.out.print("📅 Fecha de fin (YYYY-MM-DD): ");
                    String fechaFinStr = scanner.nextLine();
                    fechaFin = LocalDate.parse(fechaFinStr);
                } catch (DateTimeParseException e) {
                    System.err.println("❌ Formato incorrecto. Use YYYY-MM-DD (ej: 2024-12-31)");
                }
            }

            while (fechaFins == null) {
                try {
                    System.out.print("📅 Fecha fins (YYYY-MM-DD): ");
                    String fechaFinsStr = scanner.nextLine();
                    fechaFins = LocalDate.parse(fechaFinsStr);
                } catch (DateTimeParseException e) {
                    System.err.println("❌ Formato incorrecto. Use YYYY-MM-DD (ej: 2024-12-31)");
                }
            }

            boolean exito = controller.agregarCurso(nombre, duracion, horario, fechaFin, fechaFins);

            if (exito) {
                System.out.println("🎉 Curso agregado exitosamente!");
            } else {
                System.out.println("😞 No se pudo agregar el curso. Verifique la conexión.");
            }
        } catch (Exception e) {
            System.err.println("❌ Error inesperado: " + e.getMessage());
        }
    }

    private void buscarCursoPorId() {
        System.out.println("\n--- 🔍 BUSCAR CURSO POR ID ---");

        try {
            System.out.print("🔢 Ingrese el ID del curso: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Curso curso = controller.obtenerCursoPorId(id);

            if (curso != null) {
                System.out.println("✅ Curso encontrado:");
                System.out.println("   • ID: " + curso.getIdCurso());
                System.out.println("   • Nombre: " + curso.getNombreCurso());
                System.out.println("   • Duración: " + curso.getDuration());
                System.out.println("   • Horario: " + curso.getHorario());
                System.out.println("   • Fecha Fin: " + curso.getFechaFin());
                System.out.println("   • Fecha Fins: " + curso.getFechaFins());
            } else {
                System.out.println("❌ No se encontró ningún curso con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("❌ Error: Ingrese un ID válido (número)");
            scanner.nextLine();
        }
    }

    private void actualizarCurso() {
        System.out.println("\n--- ✏️  ACTUALIZAR CURSO ---");

        try {
            System.out.print("🔢 Ingrese el ID del curso a actualizar: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Curso cursoExistente = controller.obtenerCursoPorId(id);
            if (cursoExistente == null) {
                System.out.println("❌ No existe un curso con ID: " + id);
                return;
            }

            System.out.println("📝 Curso actual: " + cursoExistente);
            System.out.println("Ingrese los nuevos datos:");

            System.out.print("📝 Nuevo nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("⏱️  Nueva duración: ");
            String duracion = scanner.nextLine();

            System.out.print("🕐 Nuevo horario: ");
            String horario = scanner.nextLine();

            System.out.print("📅 Nueva fecha fin (YYYY-MM-DD): ");
            LocalDate fechaFin = LocalDate.parse(scanner.nextLine());

            System.out.print("📅 Nueva fecha fins (YYYY-MM-DD): ");
            LocalDate fechaFins = LocalDate.parse(scanner.nextLine());

            boolean exito = controller.actualizarCurso(id, nombre, duracion, horario, fechaFin, fechaFins);

            if (exito) {
                System.out.println("🎉 Curso actualizado exitosamente!");
            } else {
                System.out.println("😞 No se pudo actualizar el curso.");
            }
        } catch (DateTimeParseException e) {
            System.err.println("❌ Error en formato de fecha. Use YYYY-MM-DD");
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private void eliminarCurso() {
        System.out.println("\n--- 🗑️  ELIMINAR CURSO ---");

        try {
            System.out.print("🔢 Ingrese el ID del curso a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Curso curso = controller.obtenerCursoPorId(id);
            if (curso == null) {
                System.out.println("❌ No existe un curso con ID: " + id);
                return;
            }

            System.out.println("⚠️  CURSO A ELIMINAR:");
            System.out.println("   • ID: " + curso.getIdCurso());
            System.out.println("   • Nombre: " + curso.getNombreCurso());
            System.out.println("   • Esta acción NO se puede deshacer");

            System.out.print("❓ ¿Está completamente seguro? (escriba 'SI' para confirmar): ");
            String confirmacion = scanner.nextLine();

            if (confirmacion.equalsIgnoreCase("SI")) {
                boolean exito = controller.eliminarCurso(id);
                if (exito) {
                    System.out.println("🎉 Curso eliminado exitosamente!");
                } else {
                    System.out.println("😞 No se pudo eliminar el curso.");
                }
            } else {
                System.out.println("✅ Eliminación cancelada.");
            }
        } catch (Exception e) {
            System.err.println("❌ Error: Ingrese un ID válido");
            scanner.nextLine();
        }
    }
}