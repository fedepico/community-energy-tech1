package com.energia.comunitaria.model;

/**
 * Clase que representa un Proyecto de Energía Limpia.
 *
 * Los proyectos son las instalaciones que generan energía limpia en cada
 * comunidad (solar, eólica, hidrógeno verde).
 *
 * @author Sistema de Gestión Energética Comunitaria
 * @version 1.0
 */
public class EnergyProject {

    // Atributos
    private int projectId;              // ID único del proyecto
    private int communityId;            // ID de la comunidad
    private String tipoProyecto;        // Tipo: solar, eolica, hidrogeno
    private double capacidadMW;         // Capacidad instalada en MW
    private String fechaLanzamiento;    // Fecha de inicio (formato: YYYY-MM-DD)
    private String estado;              // Estado: operativo, en_construccion, planeacion

    // Constructor vacío
    public EnergyProject() {
    }

    // Constructor completo
    public EnergyProject(int projectId, int communityId, String tipoProyecto,
                         double capacidadMW, String fechaLanzamiento, String estado) {
        this.projectId = projectId;
        this.communityId = communityId;
        this.tipoProyecto = tipoProyecto;
        this.capacidadMW = capacidadMW;
        this.fechaLanzamiento = fechaLanzamiento;
        this.estado = estado;
    }

    // Getters y Setters
    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }

    public int getCommunityId() { return communityId; }
    public void setCommunityId(int communityId) { this.communityId = communityId; }

    public String getTipoProyecto() { return tipoProyecto; }
    public void setTipoProyecto(String tipoProyecto) { this.tipoProyecto = tipoProyecto; }

    public double getCapacidadMW() { return capacidadMW; }
    public void setCapacidadMW(double capacidadMW) { this.capacidadMW = capacidadMW; }

    public String getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(String fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format(
                "EnergyProject{id=%d, communityId=%d, tipo='%s', capacidad=%.3f MW, " +
                        "fecha='%s', estado='%s'}",
                projectId, communityId, tipoProyecto, capacidadMW, fechaLanzamiento, estado
        );
    }
}