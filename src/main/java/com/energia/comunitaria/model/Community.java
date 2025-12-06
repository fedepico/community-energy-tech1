package com.energia.comunitaria.model;

/**
 * Clase que representa una Comunidad Energética.
 *
 * Una comunidad energética es un grupo de personas, hogares o municipios que
 * generan, distribuyen y consumen su propia energía limpia de forma colectiva.
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class Community {

    // ========================================================================
    // ATRIBUTOS
    // ========================================================================

    /**
     * Identificador único de la comunidad energética.
     * Es la llave primaria en la base de datos.
     */
    private int communityId;

    /**
     * Nombre descriptivo de la comunidad energética.
     * Ejemplo: "Comunidad Solar Paz", "Energía Verde Valle"
     */
    private String nombre;

    /**
     * Región o departamento donde se encuentra la comunidad.
     * Ejemplo: "Antioquia", "Valle del Cauca", "Cundinamarca"
     */
    private String region;

    /**
     * Número total de personas que viven en la comunidad.
     */
    private int poblacion;

    /**
     * Año en que se inició la iniciativa energética en la comunidad.
     * Ejemplo: 2020, 2021, 2022
     */
    private int anyoInicio;

    /**
     * Meta de generación de energía en megavatios (MW) para la comunidad.
     * Representa el objetivo de producción energética que se desea alcanzar.
     */
    private double metaEnergiaMW;

    // ========================================================================
    // CONSTRUCTORES
    // ========================================================================

    /**
     * Constructor vacío.
     * Necesario para crear instancias sin parámetros y establecer
     * los valores posteriormente mediante setters.
     */
    public Community() {
        // Constructor vacío
    }

    /**
     * Constructor completo con todos los parámetros.
     *
     * @param communityId Identificador único de la comunidad
     * @param nombre Nombre de la comunidad
     * @param region Región o departamento
     * @param poblacion Número de personas
     * @param anyoInicio Año de inicio de la iniciativa
     * @param metaEnergiaMW Meta de generación en MW
     */
    public Community(int communityId, String nombre, String region,
                     int poblacion, int anyoInicio, double metaEnergiaMW) {
        this.communityId = communityId;
        this.nombre = nombre;
        this.region = region;
        this.poblacion = poblacion;
        this.anyoInicio = anyoInicio;
        this.metaEnergiaMW = metaEnergiaMW;
    }

    // ========================================================================
    // GETTERS Y SETTERS
    // ========================================================================

    /**
     * Obtiene el identificador de la comunidad.
     * @return El ID de la comunidad
     */
    public int getCommunityId() {
        return communityId;
    }

    /**
     * Establece el identificador de la comunidad.
     * @param communityId El ID de la comunidad
     */
    public void setCommunityId(int communityId) {
        this.communityId = communityId;
    }

    /**
     * Obtiene el nombre de la comunidad.
     * @return El nombre de la comunidad
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la comunidad.
     * @param nombre El nombre de la comunidad
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la región donde se encuentra la comunidad.
     * @return La región o departamento
     */
    public String getRegion() {
        return region;
    }

    /**
     * Establece la región donde se encuentra la comunidad.
     * @param region La región o departamento
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Obtiene el número de personas en la comunidad.
     * @return La población de la comunidad
     */
    public int getPoblacion() {
        return poblacion;
    }

    /**
     * Establece el número de personas en la comunidad.
     * @param poblacion La población de la comunidad
     */
    public void setPoblacion(int poblacion) {
        this.poblacion = poblacion;
    }

    /**
     * Obtiene el año de inicio de la iniciativa energética.
     * @return El año de inicio
     */
    public int getAnyoInicio() {
        return anyoInicio;
    }

    /**
     * Establece el año de inicio de la iniciativa energética.
     * @param anyoInicio El año de inicio
     */
    public void setAnyoInicio(int anyoInicio) {
        this.anyoInicio = anyoInicio;
    }

    /**
     * Obtiene la meta de generación de energía en MW.
     * @return La meta de energía en megavatios
     */
    public double getMetaEnergiaMW() {
        return metaEnergiaMW;
    }

    /**
     * Establece la meta de generación de energía en MW.
     * @param metaEnergiaMW La meta de energía en megavatios
     */
    public void setMetaEnergiaMW(double metaEnergiaMW) {
        this.metaEnergiaMW = metaEnergiaMW;
    }

    // ========================================================================
    // MÉTODOS
    // ========================================================================

    /**
     * Representación en cadena de texto de la comunidad.
     * Útil para imprimir la información de la comunidad en consola.
     *
     * @return Cadena con la información de la comunidad
     */
    @Override
    public String toString() {
        return String.format(
                "Community{id=%d, nombre='%s', region='%s', poblacion=%d, " +
                        "anyoInicio=%d, metaEnergiaMW=%.3f MW}",
                communityId, nombre, region, poblacion, anyoInicio, metaEnergiaMW
        );
    }
}
