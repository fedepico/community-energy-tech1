package com.energia.comunitaria.app;

import com.energia.comunitaria.dao.CommunityDAO;
import com.energia.comunitaria.dao.HouseholdDAO;
import com.energia.comunitaria.model.Community;
import com.energia.comunitaria.model.Household;
import com.energia.comunitaria.util.DatabaseConnection;

import java.util.List;
import java.util.Scanner;

/**
 * Aplicación principal del Sistema de Gestión de Comunidades Energéticas.
 *
 * Esta aplicación permite gestionar comunidades energéticas y sus hogares
 * mediante una interfaz de consola interactiva. Implementa el patrón DAO
 * para el acceso a datos y JDBC para la conexión a MySQL.
 *
 * Funcionalidades:
 * - Gestión de comunidades (CRUD completo)
 * - Gestión de hogares (CRUD completo)
 * - Consultas y reportes
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class CommunityEnergyApp {

    // ========================================================================
    // ATRIBUTOS
    // ========================================================================

    /** Scanner para leer entrada del usuario */
    private static final Scanner scanner = new Scanner(System.in);

    /** DAO para operaciones con comunidades */
    private static final CommunityDAO communityDAO = new CommunityDAO();

    /** DAO para operaciones con hogares */
    private static final HouseholdDAO householdDAO = new HouseholdDAO();

    // ========================================================================
    // MÉTODO PRINCIPAL
    // ========================================================================

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        mostrarBienvenida();

        // Verificar conexión a la base de datos antes de continuar
        if (!DatabaseConnection.testConnection()) {
            System.err.println("\n❌ No se pudo conectar a la base de datos.");
            DatabaseConnection.printConnectionHelp();
            return;
        }

        // Bucle principal del menú
        boolean continuar = true;

        while (continuar) {
            try {
                mostrarMenuPrincipal();
                int opcion = leerOpcion();

                continuar = procesarOpcion(opcion);

            } catch (Exception e) {
                System.err.println("\n❌ Error inesperado: " + e.getMessage());
                e.printStackTrace();
            }

            System.out.println(); // Línea en blanco entre operaciones
        }

        despedida();
        scanner.close();
    }

    // ========================================================================
    // MÉTODOS DE INTERFAZ DE USUARIO
    // ========================================================================

    /**
     * Muestra el mensaje de bienvenida.
     */
    private static void mostrarBienvenida() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓN DE COMUNIDADES ENERGÉTICAS            ║");
        System.out.println("║                                                               ║");
        System.out.println("║  Gestión de Energía Limpia Comunitaria                       ║");
        System.out.println("║  Versión 1.0 - Desarrollado con Java + JDBC + MySQL          ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }

    /**
     * Muestra el menú principal de opciones.
     */
    private static void mostrarMenuPrincipal() {
        System.out.println("\n┌─────────────────────────────────────────────────────────────┐");
        System.out.println("│                      MENÚ PRINCIPAL                         │");
        System.out.println("├─────────────────────────────────────────────────────────────┤");
        System.out.println("│  GESTIÓN DE COMUNIDADES                                     │");
        System.out.println("│    1. Listar todas las comunidades                          │");
        System.out.println("│    2. Buscar comunidad por ID                               │");
        System.out.println("│    3. Insertar nueva comunidad                              │");
        System.out.println("│    4. Actualizar comunidad                                  │");
        System.out.println("│    5. Eliminar comunidad                                    │");
        System.out.println("│    6. Buscar comunidades por región                         │");
        System.out.println("│                                                             │");
        System.out.println("│  GESTIÓN DE HOGARES                                         │");
        System.out.println("│    7. Listar todos los hogares                              │");
        System.out.println("│    8. Buscar hogar por ID                                   │");
        System.out.println("│    9. Insertar nuevo hogar                                  │");
        System.out.println("│   10. Actualizar hogar                                      │");
        System.out.println("│   11. Eliminar hogar                                        │");
        System.out.println("│   12. Listar hogares de una comunidad                       │");
        System.out.println("│                                                             │");
        System.out.println("│    0. Salir                                                 │");
        System.out.println("└─────────────────────────────────────────────────────────────┘");
        System.out.print("\n➤ Seleccione una opción: ");
    }

    /**
     * Muestra el mensaje de despedida.
     */
    private static void despedida() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║  Gracias por usar el Sistema de Comunidades Energéticas      ║");
        System.out.println("║  ¡Hacia una transición energética justa y sostenible!        ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");
    }

    // ========================================================================
    // MÉTODOS DE PROCESAMIENTO
    // ========================================================================

    /**
     * Procesa la opción seleccionada por el usuario.
     *
     * @param opcion Número de opción seleccionada
     * @return true si debe continuar el programa, false si debe terminar
     */
    private static boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:  listarComunidades();         break;
            case 2:  buscarComunidadPorId();      break;
            case 3:  insertarComunidad();         break;
            case 4:  actualizarComunidad();       break;
            case 5:  eliminarComunidad();         break;
            case 6:  buscarComunidadesPorRegion(); break;
            case 7:  listarHogares();             break;
            case 8:  buscarHogarPorId();          break;
            case 9:  insertarHogar();             break;
            case 10: actualizarHogar();           break;
            case 11: eliminarHogar();             break;
            case 12: listarHogaresPorComunidad(); break;
            case 0:  return false; // Salir del programa
            default:
                System.out.println("\n❌ Opción no válida. Intente nuevamente.");
        }

        return true; // Continuar ejecutando
    }

    // ========================================================================
    // OPERACIONES CON COMUNIDADES
    // ========================================================================

    /**
     * Lista todas las comunidades registradas.
     */
    private static void listarComunidades() {
        System.out.println("\n═══ LISTA DE COMUNIDADES ENERGÉTICAS ═══");

        List<Community> comunidades = communityDAO.listarTodos();

        if (comunidades.isEmpty()) {
            System.out.println("No hay comunidades registradas.");
        } else {
            System.out.println("\nTotal de comunidades: " + comunidades.size());
            System.out.println("─".repeat(100));
            System.out.printf("%-5s %-30s %-20s %-10s %-10s %-12s%n",
                    "ID", "Nombre", "Región", "Población", "Año", "Meta (MW)");
            System.out.println("─".repeat(100));

            for (Community c : comunidades) {
                System.out.printf("%-5d %-30s %-20s %-10d %-10d %-12.3f%n",
                        c.getCommunityId(), c.getNombre(), c.getRegion(),
                        c.getPoblacion(), c.getAnyoInicio(), c.getMetaEnergiaMW());
            }
            System.out.println("─".repeat(100));
        }
    }

    /**
     * Busca y muestra una comunidad por su ID.
     */
    private static void buscarComunidadPorId() {
        System.out.println("\n═══ BUSCAR COMUNIDAD POR ID ═══");

        int id = leerEntero("Ingrese el ID de la comunidad: ");
        Community community = communityDAO.buscarPorId(id);

        if (community != null) {
            System.out.println("\n✓ Comunidad encontrada:");
            mostrarDetallesComunidad(community);
        } else {
            System.out.println("\n❌ No se encontró una comunidad con ID: " + id);
        }
    }

    /**
     * Inserta una nueva comunidad.
     */
    private static void insertarComunidad() {
        System.out.println("\n═══ INSERTAR NUEVA COMUNIDAD ═══");

        scanner.nextLine(); // Limpiar buffer

        System.out.print("Nombre de la comunidad: ");
        String nombre = scanner.nextLine();

        System.out.print("Región (departamento): ");
        String region = scanner.nextLine();

        int poblacion = leerEntero("Población: ");
        int anyoInicio = leerEntero("Año de inicio: ");
        double metaMW = leerDouble("Meta de energía (MW): ");

        // Crear el objeto Community (sin ID, se genera automáticamente)
        Community community = new Community(0, nombre, region, poblacion, anyoInicio, metaMW);

        int filasAfectadas = communityDAO.insertar(community);

        if (filasAfectadas > 0) {
            System.out.println("\n✓ Comunidad insertada exitosamente.");
        } else {
            System.out.println("\n❌ Error al insertar la comunidad.");
        }
    }

    /**
     * Actualiza una comunidad existente.
     */
    private static void actualizarComunidad() {
        System.out.println("\n═══ ACTUALIZAR COMUNIDAD ═══");

        int id = leerEntero("Ingrese el ID de la comunidad a actualizar: ");
        Community community = communityDAO.buscarPorId(id);

        if (community == null) {
            System.out.println("\n❌ No se encontró una comunidad con ID: " + id);
            return;
        }

        System.out.println("\n✓ Comunidad actual:");
        mostrarDetallesComunidad(community);

        scanner.nextLine(); // Limpiar buffer

        System.out.println("\nIngrese los nuevos valores (Enter para mantener el actual):");

        System.out.print("Nuevo nombre [" + community.getNombre() + "]: ");
        String nuevoNombre = scanner.nextLine();
        if (!nuevoNombre.trim().isEmpty()) {
            community.setNombre(nuevoNombre);
        }

        System.out.print("Nueva región [" + community.getRegion() + "]: ");
        String nuevaRegion = scanner.nextLine();
        if (!nuevaRegion.trim().isEmpty()) {
            community.setRegion(nuevaRegion);
        }

        System.out.print("Nueva población [" + community.getPoblacion() + "]: ");
        String nuevaPoblacion = scanner.nextLine();
        if (!nuevaPoblacion.trim().isEmpty()) {
            community.setPoblacion(Integer.parseInt(nuevaPoblacion));
        }

        System.out.print("Nuevo año de inicio [" + community.getAnyoInicio() + "]: ");
        String nuevoAnyo = scanner.nextLine();
        if (!nuevoAnyo.trim().isEmpty()) {
            community.setAnyoInicio(Integer.parseInt(nuevoAnyo));
        }

        System.out.print("Nueva meta MW [" + community.getMetaEnergiaMW() + "]: ");
        String nuevaMeta = scanner.nextLine();
        if (!nuevaMeta.trim().isEmpty()) {
            community.setMetaEnergiaMW(Double.parseDouble(nuevaMeta));
        }

        int filasAfectadas = communityDAO.actualizar(community);

        if (filasAfectadas > 0) {
            System.out.println("\n✓ Comunidad actualizada exitosamente.");
        } else {
            System.out.println("\n❌ Error al actualizar la comunidad.");
        }
    }

    /**
     * Elimina una comunidad.
     */
    private static void eliminarComunidad() {
        System.out.println("\n═══ ELIMINAR COMUNIDAD ═══");

        int id = leerEntero("Ingrese el ID de la comunidad a eliminar: ");
        Community community = communityDAO.buscarPorId(id);

        if (community == null) {
            System.out.println("\n❌ No se encontró una comunidad con ID: " + id);
            return;
        }

        mostrarDetallesComunidad(community);

        scanner.nextLine(); // Limpiar buffer
        System.out.print("\n⚠️  ¿Está seguro de eliminar esta comunidad? (S/N): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            int filasAfectadas = communityDAO.eliminar(id);

            if (filasAfectadas > 0) {
                System.out.println("\n✓ Comunidad eliminada exitosamente.");
            } else {
                System.out.println("\n❌ Error al eliminar la comunidad.");
            }
        } else {
            System.out.println("\n Operación cancelada.");
        }
    }

    /**
     * Busca comunidades por región.
     */
    private static void buscarComunidadesPorRegion() {
        System.out.println("\n═══ BUSCAR COMUNIDADES POR REGIÓN ═══");

        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese el nombre de la región: ");
        String region = scanner.nextLine();

        List<Community> comunidades = communityDAO.buscarPorRegion(region);

        if (comunidades.isEmpty()) {
            System.out.println("\n❌ No se encontraron comunidades en la región: " + region);
        } else {
            System.out.println("\n✓ Comunidades encontradas en " + region + ": " + comunidades.size());
            System.out.println("─".repeat(100));

            for (Community c : comunidades) {
                System.out.printf("%-5d %-30s %-10d %-10d %-12.3f MW%n",
                        c.getCommunityId(), c.getNombre(), c.getPoblacion(),
                        c.getAnyoInicio(), c.getMetaEnergiaMW());
            }
            System.out.println("─".repeat(100));
        }
    }

    // ========================================================================
    // OPERACIONES CON HOGARES
    // ========================================================================

    /**
     * Lista todos los hogares.
     */
    private static void listarHogares() {
        System.out.println("\n═══ LISTA DE HOGARES ═══");

        List<Household> hogares = householdDAO.listarTodos();

        if (hogares.isEmpty()) {
            System.out.println("No hay hogares registrados.");
        } else {
            System.out.println("\nTotal de hogares: " + hogares.size());
            System.out.println("─".repeat(100));
            System.out.printf("%-5s %-15s %-40s %-12s %-10s%n",
                    "ID", "ID Comunidad", "Dirección", "Residentes", "Nivel");
            System.out.println("─".repeat(100));

            for (Household h : hogares) {
                System.out.printf("%-5d %-15d %-40s %-12d %-10s%n",
                        h.getHouseholdId(), h.getCommunityId(), h.getDireccion(),
                        h.getNumResidentes(), h.getNivelSocioeco());
            }
            System.out.println("─".repeat(100));
        }
    }

    /**
     * Busca un hogar por ID.
     */
    private static void buscarHogarPorId() {
        System.out.println("\n═══ BUSCAR HOGAR POR ID ═══");

        int id = leerEntero("Ingrese el ID del hogar: ");
        Household household = householdDAO.buscarPorId(id);

        if (household != null) {
            System.out.println("\n✓ Hogar encontrado:");
            System.out.println(household);
        } else {
            System.out.println("\n❌ No se encontró un hogar con ID: " + id);
        }
    }

    /**
     * Inserta un nuevo hogar.
     */
    private static void insertarHogar() {
        System.out.println("\n═══ INSERTAR NUEVO HOGAR ═══");

        int communityId = leerEntero("ID de la comunidad: ");

        scanner.nextLine(); // Limpiar buffer
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();

        int numResidentes = leerEntero("Número de residentes: ");

        System.out.print("Nivel socioeconómico (A/B/C/D): ");
        String nivel = scanner.nextLine().toUpperCase();

        Household household = new Household(0, communityId, direccion, numResidentes, nivel);

        int filasAfectadas = householdDAO.insertar(household);

        if (filasAfectadas > 0) {
            System.out.println("\n✓ Hogar insertado exitosamente.");
        } else {
            System.out.println("\n❌ Error al insertar el hogar.");
        }
    }

    /**
     * Actualiza un hogar existente.
     */
    private static void actualizarHogar() {
        System.out.println("\n═══ ACTUALIZAR HOGAR ═══");

        int id = leerEntero("Ingrese el ID del hogar a actualizar: ");
        Household household = householdDAO.buscarPorId(id);

        if (household == null) {
            System.out.println("\n❌ No se encontró un hogar con ID: " + id);
            return;
        }

        System.out.println("\n✓ Hogar actual: " + household);

        scanner.nextLine(); // Limpiar buffer

        System.out.println("\nIngrese los nuevos valores (Enter para mantener):");

        System.out.print("Nueva dirección [" + household.getDireccion() + "]: ");
        String nuevaDireccion = scanner.nextLine();
        if (!nuevaDireccion.trim().isEmpty()) {
            household.setDireccion(nuevaDireccion);
        }

        System.out.print("Nuevo número de residentes [" + household.getNumResidentes() + "]: ");
        String nuevoNumResidentes = scanner.nextLine();
        if (!nuevoNumResidentes.trim().isEmpty()) {
            household.setNumResidentes(Integer.parseInt(nuevoNumResidentes));
        }

        System.out.print("Nuevo nivel socioeconómico [" + household.getNivelSocioeco() + "]: ");
        String nuevoNivel = scanner.nextLine();
        if (!nuevoNivel.trim().isEmpty()) {
            household.setNivelSocioeco(nuevoNivel.toUpperCase());
        }

        int filasAfectadas = householdDAO.actualizar(household);

        if (filasAfectadas > 0) {
            System.out.println("\n✓ Hogar actualizado exitosamente.");
        } else {
            System.out.println("\n❌ Error al actualizar el hogar.");
        }
    }

    /**
     * Elimina un hogar.
     */
    private static void eliminarHogar() {
        System.out.println("\n═══ ELIMINAR HOGAR ═══");

        int id = leerEntero("Ingrese el ID del hogar a eliminar: ");
        Household household = householdDAO.buscarPorId(id);

        if (household == null) {
            System.out.println("\n❌ No se encontró un hogar con ID: " + id);
            return;
        }

        System.out.println("\n✓ Hogar: " + household);

        scanner.nextLine(); // Limpiar buffer
        System.out.print("\n⚠️  ¿Está seguro de eliminar este hogar? (S/N): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            int filasAfectadas = householdDAO.eliminar(id);

            if (filasAfectadas > 0) {
                System.out.println("\n✓ Hogar eliminado exitosamente.");
            } else {
                System.out.println("\n❌ Error al eliminar el hogar.");
            }
        } else {
            System.out.println("\nℹ Operación cancelada.");
        }
    }

    /**
     * Lista hogares de una comunidad específica.
     */
    private static void listarHogaresPorComunidad() {
        System.out.println("\n═══ HOGARES POR COMUNIDAD ═══");

        int communityId = leerEntero("Ingrese el ID de la comunidad: ");

        List<Household> hogares = householdDAO.buscarPorComunidad(communityId);

        if (hogares.isEmpty()) {
            System.out.println("\n❌ No hay hogares registrados en esa comunidad.");
        } else {
            System.out.println("\n✓ Hogares encontrados: " + hogares.size());
            System.out.println("─".repeat(80));

            for (Household h : hogares) {
                System.out.printf("ID: %-5d | %-35s | Residentes: %-3d | Nivel: %s%n",
                        h.getHouseholdId(), h.getDireccion(),
                        h.getNumResidentes(), h.getNivelSocioeco());
            }
            System.out.println("─".repeat(80));
        }
    }

    // ========================================================================
    // MÉTODOS AUXILIARES
    // ========================================================================

    /**
     * Lee una opción numérica del usuario.
     */
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }

    /**
     * Lee un número entero con mensaje personalizado.
     */
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Valor inválido, usando 0.");
            return 0;
        }
    }

    /**
     * Lee un número decimal con mensaje personalizado.
     */
    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Valor inválido, usando 0.0.");
            return 0.0;
        }
    }

    /**
     * Muestra los detalles de una comunidad de forma formateada.
     */
    private static void mostrarDetallesComunidad(Community c) {
        System.out.println("─".repeat(60));
        System.out.println("  ID:            " + c.getCommunityId());
        System.out.println("  Nombre:        " + c.getNombre());
        System.out.println("  Región:        " + c.getRegion());
        System.out.println("  Población:     " + c.getPoblacion() + " personas");
        System.out.println("  Año de inicio: " + c.getAnyoInicio());
        System.out.println("  Meta energía:  " + c.getMetaEnergiaMW() + " MW");
        System.out.println("─".repeat(60));
    }
}