
package com.ucompensar.sistemaproyectosestudiantes.dao;

import com.ucompensar.sistemaproyectosestudiantes.model.entity.Entregable;
import jakarta.persistence.EntityManager;

public class EntregableDAO extends GenericDAO<Entregable, Long> {
    public EntregableDAO(EntityManager em) { super(em, Entregable.class); }
}