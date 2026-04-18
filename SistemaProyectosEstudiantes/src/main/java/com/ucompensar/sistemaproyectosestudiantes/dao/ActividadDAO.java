
package com.ucompensar.sistemaproyectosestudiantes.dao;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Actividad;
import jakarta.persistence.EntityManager;

public class ActividadDAO extends GenericDAO<Actividad, Long> {
    public ActividadDAO(EntityManager em) { super(em, Actividad.class); }
}