
package com.ucompensar.sistemaproyectosestudiantes.dao;


import com.ucompensar.sistemaproyectosestudiantes.model.entity.Estudiante;
import jakarta.persistence.EntityManager;

public class EstudianteDAO extends GenericDAO<Estudiante, Long> {
    public EstudianteDAO(EntityManager em) { super(em, Estudiante.class); }
}