/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "actividades")
public class Actividad {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_actividad")
    private Long idActividad;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(name = "fecha_entrega", nullable = false)
    private LocalDate fechaEntrega;

    @ManyToOne
    @JoinColumn(name = "id_proyecto", nullable = false)
    private Proyecto proyecto;

    @JsonIgnore
    @OneToMany(mappedBy = "actividad", cascade = CascadeType.ALL)
    private List<Entregable> entregables;

    @Transient private Long idProyecto;

    public Long getIdActividad() { return idActividad; }
    public void setIdActividad(Long id) { this.idActividad = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { this.descripcion = d; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate f) { this.fechaEntrega = f; }
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto p) { this.proyecto = p; }
    public List<Entregable> getEntregables() { return entregables; }
    public void setEntregables(List<Entregable> e) { this.entregables = e; }

    @JsonProperty("idProyecto")
    public Long getIdProyecto() {
        return proyecto != null ? proyecto.getIdProyecto() : idProyecto;
    }
    public void setIdProyecto(Long id) { this.idProyecto = id; }
}