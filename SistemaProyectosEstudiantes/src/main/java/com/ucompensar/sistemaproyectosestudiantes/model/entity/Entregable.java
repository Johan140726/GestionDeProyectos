/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.model.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "entregables")
public class Entregable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entregable")
    private Long idEntregable;

    @ManyToOne
    @JoinColumn(name = "id_actividad", nullable = false)
    private Actividad actividad;

    @ManyToOne
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Estudiante estudiante;

    @Column(nullable = false, length = 20)
    private String estado; // pendiente | en_progreso | entregado

    @Column(name = "fecha_subida")
    private LocalDate fechaSubida;

    @Transient private Long idActividad;
    @Transient private Long idEstudiante;

    public Long getIdEntregable() { return idEntregable; }
    public void setIdEntregable(Long id) { this.idEntregable = id; }
    public Actividad getActividad() { return actividad; }
    public void setActividad(Actividad a) { this.actividad = a; }
    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante e) { this.estudiante = e; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFechaSubida() { return fechaSubida; }
    public void setFechaSubida(LocalDate f) { this.fechaSubida = f; }

    @JsonProperty("idActividad")
    public Long getIdActividad() {
        return actividad != null ? actividad.getIdActividad() : idActividad;
    }
    public void setIdActividad(Long id) { this.idActividad = id; }

    @JsonProperty("idEstudiante")
    public Long getIdEstudiante() {
        return estudiante != null ? estudiante.getIdEstudiante() : idEstudiante;
    }
    public void setIdEstudiante(Long id) { this.idEstudiante = id; }
}
