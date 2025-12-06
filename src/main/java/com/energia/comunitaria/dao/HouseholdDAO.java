package com.energia.comunitaria.dao;

import com.energia.comunitaria.model.Household;
import com.energia.comunitaria.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la entidad Household (Hogares).
 * Proporciona operaciones CRUD para gestionar hogares en la base de datos.
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class HouseholdDAO {

    // Consultas SQL
    private static final String SQL_INSERT =
            "INSERT INTO households (community_id, direccion, num_residentes, nivel_socioeco) " +
                    "VALUES (?, ?, ?, ?)";

    private static final String SQL_SELECT_ALL =
            "SELECT household_id, community_id, direccion, num_residentes, nivel_socioeco " +
                    "FROM households ORDER BY household_id";

    private static final String SQL_SELECT_BY_ID =
            "SELECT household_id, community_id, direccion, num_residentes, nivel_socioeco " +
                    "FROM households WHERE household_id = ?";

    private static final String SQL_UPDATE =
            "UPDATE households SET community_id = ?, direccion = ?, num_residentes = ?, " +
                    "nivel_socioeco = ? WHERE household_id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM households WHERE household_id = ?";

    private static final String SQL_SELECT_BY_COMMUNITY =
            "SELECT household_id, community_id, direccion, num_residentes, nivel_socioeco " +
                    "FROM households WHERE community_id = ? ORDER BY household_id";

    /**
     * Inserta un nuevo hogar en la base de datos.
     */
    public int insertar(Household household) {
        int filasAfectadas = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {

            ps.setInt(1, household.getCommunityId());
            ps.setString(2, household.getDireccion());
            ps.setInt(3, household.getNumResidentes());
            ps.setString(4, household.getNivelSocioeco());

            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al insertar hogar: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Lista todos los hogares.
     */
    public List<Household> listarTodos() {
        List<Household> hogares = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Household household = mapearResultSet(rs);
                hogares.add(household);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar hogares: " + e.getMessage());
            e.printStackTrace();
        }

        return hogares;
    }

    /**
     * Busca un hogar por su ID.
     */
    public Household buscarPorId(int householdId) {
        Household household = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {

            ps.setInt(1, householdId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    household = mapearResultSet(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar hogar: " + e.getMessage());
            e.printStackTrace();
        }

        return household;
    }

    /**
     * Actualiza un hogar existente.
     */
    public int actualizar(Household household) {
        int filasAfectadas = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setInt(1, household.getCommunityId());
            ps.setString(2, household.getDireccion());
            ps.setInt(3, household.getNumResidentes());
            ps.setString(4, household.getNivelSocioeco());
            ps.setInt(5, household.getHouseholdId());

            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar hogar: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Elimina un hogar.
     */
    public int eliminar(int householdId) {
        int filasAfectadas = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, householdId);
            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar hogar: " + e.getMessage());
            e.printStackTrace();
        }

        return filasAfectadas;
    }

    /**
     * Busca hogares por comunidad.
     */
    public List<Household> buscarPorComunidad(int communityId) {
        List<Household> hogares = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_COMMUNITY)) {

            ps.setInt(1, communityId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Household household = mapearResultSet(rs);
                    hogares.add(household);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar hogares por comunidad: " + e.getMessage());
            e.printStackTrace();
        }

        return hogares;
    }

    /**
     * Mapea un ResultSet a un objeto Household.
     */
    private Household mapearResultSet(ResultSet rs) throws SQLException {
        Household household = new Household();

        household.setHouseholdId(rs.getInt("household_id"));
        household.setCommunityId(rs.getInt("community_id"));
        household.setDireccion(rs.getString("direccion"));
        household.setNumResidentes(rs.getInt("num_residentes"));
        household.setNivelSocioeco(rs.getString("nivel_socioeco"));

        return household;
    }
}
