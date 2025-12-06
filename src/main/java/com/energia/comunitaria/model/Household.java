package com.energia.comunitaria.model;

/**
 * Clase que representa un Hogar participante en una comunidad energética.
 *
 * Los hogares son las unidades básicas de consumo en una comunidad energética.
 * Cada hogar consume energía generada por la comunidad y puede importar energía
 * de la red eléctrica cuando sea necesario.
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class Household {

    // ========================================================================
    // ATRIBUTOS
    // ========================================================================

    /**
     * Identificador único del hogar.
     * Es la llave primaria en la base de datos.
     */
    private int householdId;

    /**
     * Identificador de la comunidad a la que pertenece el hogar.
     * Es una llave foránea que referencia a la tabla communities.
     */
    private int communityId;

    /**
     * Dirección física del hogar.
     * Ejemplo: "Calle 45 #23-15", "Carrera 12 #67-89"
     */
    private String direccion;

    /**
     * Número de personas que residen en el hogar.
     * Este dato es importante para calcular el consumo per cápita.
     */
    private int numResidentes;

    /**
     * Nivel socioeconómico del hogar.
     * Puede ser: A (alto), B (medio-alto), C (medio), D (bajo)
     * Este dato ayuda a segmentar y analizar el consumo por estrato.
     */
    private String nivelSocioeco;

    // ========================================================================
    // CONSTRUCTORES
    // ========================================================================

    /**
     * Constructor vacío.
     * Necesario para crear instancias sin parámetros.
     */
    public Household() {
        // Constructor vacío
    }

    /**
     * Constructor completo con todos los parámetros.
     *
     * @param householdId Identificador único del hogar
     * @param communityId Identificador de la comunidad
     * @param direccion Dirección del hogar
     * @param numResidentes Número de residentes
     * @param nivelSocioeco Nivel socioeconómico (A, B, C, D)
     */
    public Household(int householdId, int communityId, String direccion,
                     int numResidentes, String nivelSocioeco) {
        this.householdId = householdId;
        this.communityId = communityId;
        this.direccion = direccion;
        this.numResidentes = numResidentes;
        this.nivelSocioeco = nivelSocioeco;
    }

    // ========================================================================
    // GETTERS Y SETTERS
    // ========================================================================

    public int getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(int householdId) {
        this.householdId = householdId;
    }

    public int getCommunityId() {
        return communityId;
    }

    public void setCommunityId(int communityId) {
        this.communityId = communityId;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumResidentes() {
        return numResidentes;
    }

    public void setNumResidentes(int numResidentes) {
        this.numResidentes = numResidentes;
    }

    public String getNivelSocioeco() {
        return nivelSocioeco;
    }

    public void setNivelSocioeco(String nivelSocioeco) {
        this.nivelSocioeco = nivelSocioeco;
    }

    // ========================================================================
    // MÉTODOS
    // ========================================================================

    /**
     * Representación en cadena de texto del hogar.
     *
     * @return Cadena con la información del hogar
     */
    @Override
    public String toString() {
        return String.format(
                "Household{id=%d, communityId=%d, direccion='%s', residentes=%d, nivel='%s'}",
                householdId, communityId, direccion, numResidentes, nivelSocioeco
        );
    }
}