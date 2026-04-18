
package com.ucompensar.sistemaproyectosestudiantes.dao;

import com.ucompensar.sistemaproyectosestudiantes.model.entity.Proyecto;
import jakarta.persistence.EntityManager;

public class ProyectoDAO extends GenericDAO<Proyecto, Long> {
    public ProyectoDAO(EntityManager em) { super(em, Proyecto.class); }
}