
package com.ucompensar.sistemaproyectosestudiantes.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estudiante")
    private Long idEstudiante;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 150)
    private String correo;

    @Column(name = "programa_academico", nullable = false, length = 100)
    private String programaAcademico;

    @JsonIgnore
    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL)
    private List<Entregable> entregables;

    public Long getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(Long id) { this.idEstudiante = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getProgramaAcademico() { return programaAcademico; }
    public void setProgramaAcademico(String p) { this.programaAcademico = p; }
    public List<Entregable> getEntregables() { return entregables; }
    public void setEntregables(List<Entregable> e) { this.entregables = e; }
}

