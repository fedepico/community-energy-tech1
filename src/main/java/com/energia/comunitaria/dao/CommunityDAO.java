package com.energia.comunitaria.dao;

import com.energia.comunitaria.model.Community;
import com.energia.comunitaria.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO (Data Access Object) para la entidad Community.
 *
 * Implementa el patrón DAO para separar la lógica de acceso a datos de la
 * lógica de negocio. Proporciona métodos CRUD (Create, Read, Update, Delete)
 * para gestionar comunidades energéticas en la base de datos.
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class CommunityDAO {

    // ========================================================================
    // CONSULTAS SQL PREPARADAS
    // ========================================================================

    /**
     * Consulta SQL para insertar una nueva comunidad.
     * Utiliza PreparedStatement para prevenir inyección SQL.
     */
    private static final String SQL_INSERT =
            "INSERT INTO communities (nombre, region, poblacion, anyo_inicio, meta_energia_MW) " +
                    "VALUES (?, ?, ?, ?, ?)";

    /**
     * Consulta SQL para seleccionar todas las comunidades.
     * Ordena los resultados por nombre de forma ascendente.
     */
    private static final String SQL_SELECT_ALL =
            "SELECT community_id, nombre, region, poblacion, anyo_inicio, meta_energia_MW " +
                    "FROM communities ORDER BY nombre";

    /**
     * Consulta SQL para buscar una comunidad por su ID.
     */
    private static final String SQL_SELECT_BY_ID =
            "SELECT community_id, nombre, region, poblacion, anyo_inicio, meta_energia_MW " +
                    "FROM communities WHERE community_id = ?";

    /**
     * Consulta SQL para actualizar una comunidad existente.
     */
    private static final String SQL_UPDATE =
            "UPDATE communities SET nombre = ?, region = ?, poblacion = ?, " +
                    "anyo_inicio = ?, meta_energia_MW = ? WHERE community_id = ?";

    /**
     * Consulta SQL para eliminar una comunidad por su ID.
     */
    private static final String SQL_DELETE =
            "DELETE FROM communities WHERE community_id = ?";

    /**
     * Consulta SQL para buscar comunidades por región.
     */
    private static final String SQL_SELECT_BY_REGION =
            "SELECT community_id, nombre, region, poblacion, anyo_inicio, meta_energia_MW " +
                    "FROM communities WHERE region = ? ORDER BY nombre";

    // ========================================================================
    // MÉTODOS CRUD
    // ========================================================================

    /**
     * Inserta una nueva comunidad en la base de datos.
     *
     * @param community Objeto Community con los datos a insertar
     * @return Número de filas afectadas (1 si la inserción fue exitosa, 0 si falló)
     */
    public int insertar(Community community) {
        int filasAfectadas = 0;

        // Try-with-resources: Cierra automáticamente Connection y PreparedStatement
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {

            // Establecer los parámetros de la consulta preparada
            ps.setString(1, community.getNombre());          // Parámetro 1: nombre
            ps.setString(2, community.getRegion());          // Parámetro 2: region
            ps.setInt(3, community.getPoblacion());          // Parámetro 3: poblacion
            ps.setInt(4, community.getAnyoInicio());         // Parámetro 4: anyo_inicio
            ps.setDouble(5, community.getMetaEnergiaMW());   // Parámetro 5: meta_energia_MW

            // Ejecutar la inserción
            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al insertar comunidad: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Obtiene todas las comunidades de la base de datos.
     *
     * @return Lista de objetos Community (puede estar vacía si no hay registros)
     */
    public List<Community> listarTodos() {
        List<Community> comunidades = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            // Iterar sobre los resultados y crear objetos Community
            while (rs.next()) {
                Community community = mapearResultSet(rs);
                comunidades.add(community);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar comunidades: " + e.getMessage());
            e.printStackTrace();
        }

        return comunidades;
    }

    /**
     * Busca una comunidad específica por su ID.
     *
     * @param communityId ID de la comunidad a buscar
     * @return Objeto Community si se encuentra, null si no existe
     */
    public Community buscarPorId(int communityId) {
        Community community = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {

            // Establecer el parámetro de búsqueda
            ps.setInt(1, communityId);

            // Ejecutar la consulta
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    community = mapearResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar comunidad por ID: " + e.getMessage());
            e.printStackTrace();
        }

        return community;
    }

    /**
     * Actualiza los datos de una comunidad existente.
     *
     * @param community Objeto Community con los datos actualizados (debe incluir el ID)
     * @return Número de filas afectadas (1 si la actualización fue exitosa, 0 si falló)
     */
    public int actualizar(Community community) {
        int filasAfectadas = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            // Establecer los parámetros de actualización
            ps.setString(1, community.getNombre());
            ps.setString(2, community.getRegion());
            ps.setInt(3, community.getPoblacion());
            ps.setInt(4, community.getAnyoInicio());
            ps.setDouble(5, community.getMetaEnergiaMW());
            ps.setInt(6, community.getCommunityId());  // WHERE community_id = ?

            // Ejecutar la actualización
            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar comunidad: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Elimina una comunidad de la base de datos.
     *
     * ADVERTENCIA: Esta operación es irreversible y puede causar eliminación
     * en cascada de registros relacionados (hogares, proyectos, etc.) si están
     * configuradas las restricciones de clave foránea con ON DELETE CASCADE.
     *
     * @param communityId ID de la comunidad a eliminar
     * @return Número de filas afectadas (1 si la eliminación fue exitosa, 0 si falló)
     */
    public int eliminar(int communityId) {
        int filasAfectadas = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            // Establecer el ID de la comunidad a eliminar
            ps.setInt(1, communityId);

            // Ejecutar la eliminación
            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar comunidad: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Busca comunidades por región.
     *
     * @param region Nombre de la región (ej: "Antioquia", "Valle del Cauca")
     * @return Lista de comunidades en esa región
     */
    public List<Community> buscarPorRegion(String region) {
        List<Community> comunidades = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_REGION)) {

            ps.setString(1, region);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Community community = mapearResultSet(rs);
                    comunidades.add(community);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar comunidades por región: " + e.getMessage());
            e.printStackTrace();
        }

        return comunidades;
    }

    // ========================================================================
    // MÉTODOS AUXILIARES
    // ========================================================================

    /**
     * Mapea un ResultSet a un objeto Community.
     *
     * Este método auxiliar extrae los datos de un ResultSet y crea un objeto
     * Community con esos datos. Es útil para evitar duplicación de código.
     *
     * @param rs ResultSet posicionado en la fila a mapear
     * @return Objeto Community con los datos del ResultSet
     * @throws SQLException Si ocurre un error al leer los datos
     */
    private Community mapearResultSet(ResultSet rs) throws SQLException {
        Community community = new Community();

        community.setCommunityId(rs.getInt("community_id"));
        community.setNombre(rs.getString("nombre"));
        community.setRegion(rs.getString("region"));
        community.setPoblacion(rs.getInt("poblacion"));
        community.setAnyoInicio(rs.getInt("anyo_inicio"));
        community.setMetaEnergiaMW(rs.getDouble("meta_energia_MW"));

        return community;
    }
}