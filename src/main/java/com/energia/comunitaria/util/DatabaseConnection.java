package com.energia.comunitaria.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para gestionar la conexión a la base de datos MySQL.
 *
 * Esta clase implementa el patrón Singleton implícito mediante métodos estáticos
 * y proporciona conexiones a la base de datos community_energy_db.
 *
 * Características:
 * - Utiliza JDBC para conectarse a MySQL
 * - Configura parámetros de conexión optimizados
 * - Maneja excepciones de conexión de forma apropiada
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class DatabaseConnection {

    // ========================================================================
    // CONSTANTES DE CONFIGURACIÓN
    // ========================================================================

    /**
     * URL de conexión a la base de datos MySQL.
     * Formato: jdbc:mysql://[host]:[puerto]/[nombre_base_datos]?[parámetros]
     *
     * Parámetros adicionales:
     * - useSSL=false: Desactiva SSL para desarrollo local
     * - serverTimezone=UTC: Configura zona horaria del servidor
     * - allowPublicKeyRetrieval=true: Permite autenticación con clave pública
     */
    private static final String URL =
            "jdbc:mysql://mysql-1c7e2471-lenovo-18f8.j.aivencloud.com:27595/community_energy_db" +
                    "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    /**
     * Nombre de usuario de MySQL.
     * IMPORTANTE: Cambiar este valor según tu configuración local de MySQL.
     */
    private static final String USER = "avnadmin";

    /**
     * Contraseña del usuario de MySQL.
     * IMPORTANTE: Cambiar este valor según tu configuración local de MySQL.
     *
     * NOTA DE SEGURIDAD: En un entorno de producción, las credenciales
     * deberían almacenarse en variables de entorno o archivos de configuración
     * externos, no directamente en el código fuente.
     */
  //  private static final String PASSWORD = "AVNS_6-XH-_3WL95ioDtb7Tk";

    // ========================================================================
    // MÉTODOS PÚBLICOS
    // ========================================================================

    /**
     * Obtiene una conexión a la base de datos.
     *
     * Este método crea y retorna una nueva conexión cada vez que se invoca.
     * Es responsabilidad del código que llama cerrar la conexión después de usarla.
     *
     * Ejemplo de uso correcto con try-with-resources:
     * <pre>
     * try (Connection conn = DatabaseConnection.getConnection()) {
     *     // Usar la conexión aquí
     *     // Se cierra automáticamente al salir del bloque try
     * } catch (SQLException e) {
     *     e.printStackTrace();
     * }
     * </pre>
     *
     * @return Una conexión activa a la base de datos
     * @throws SQLException Si ocurre un error al establecer la conexión
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver de MySQL (opcional en JDBC 4.0+, pero recomendado)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer y retornar la conexión
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            // El driver de MySQL no se encontró en el classpath
            System.err.println("ERROR: Driver de MySQL no encontrado.");
            System.err.println("Asegúrate de tener la dependencia mysql-connector-j en tu pom.xml");
            throw new SQLException("Driver de MySQL no encontrado", e);
        }
    }

    /**
     * Verifica si la conexión a la base de datos está disponible.
     *
     * Este método intenta establecer una conexión y la cierra inmediatamente.
     * Es útil para verificar la configuración antes de ejecutar operaciones.
     *
     * @return true si la conexión es exitosa, false en caso contrario
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            // Si llegamos aquí, la conexión fue exitosa
            System.out.println("✓ Conexión a la base de datos exitosa");
            System.out.println("  Base de datos: community_energy_db");
            System.out.println("  URL: " + URL);
            return true;

        } catch (SQLException e) {
            // Error al conectar
            System.err.println("✗ Error al conectar a la base de datos:");
            System.err.println("  " + e.getMessage());
            return false;
        }
    }

    /**
     * Imprime información de ayuda para configurar la conexión.
     * Útil cuando hay problemas de conexión.
     */
    public static void printConnectionHelp() {
        System.out.println("\n=== AYUDA DE CONFIGURACIÓN DE BASE DE DATOS ===");
        System.out.println("\n1. Asegúrate de que MySQL esté ejecutándose");
        System.out.println("   - En Windows: Revisa el Administrador de Servicios");
        System.out.println("   - En Linux/Mac: sudo service mysql status");

        System.out.println("\n2. Verifica las credenciales en DatabaseConnection.java:");
        System.out.println("   - USER: " + USER);
        System.out.println("   - PASSWORD: (oculta)");

        System.out.println("\n3. Crea la base de datos ejecutando el script:");
        System.out.println("   - Archivo: community_energy_db.sql");
        System.out.println("   - Comando: mysql -u " + USER + " -p < community_energy_db.sql");

        System.out.println("\n4. Verifica que el puerto 3306 esté disponible");
        System.out.println("===============================================\n");
    }
}
