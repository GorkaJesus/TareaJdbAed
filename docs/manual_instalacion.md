# Manual de Instalación - Sistema de Gestión de Cursos

## Requisitos del Sistema
- Java 25 o superior
- XAMPP (con MariaDB/MySQL)
- Maven 3.6 o superior

## Pasos de Instalación

### 1. Instalar y Configurar XAMPP
1. Descargar e instalar XAMPP desde https://www.apachefriends.org/
2. Iniciar el panel de control de XAMPP
3. Iniciar los servicios "Apache" y "MySQL"

### 2. Configurar la Base de Datos
1. Abrir phpMyAdmin (http://localhost/phpmyadmin)
2. Ejecutar el script `sql/database_schema.sql`
3. Ejecutar el script `sql/sample_data.sql` (opcional, para datos de prueba)

### 3. Configurar la Aplicación
1. Editar `src/main/resources/database.properties`
2. Verificar que las credenciales de la BD sean correctas: