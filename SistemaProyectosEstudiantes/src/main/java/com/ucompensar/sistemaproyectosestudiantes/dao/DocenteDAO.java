
package com.ucompensar.sistemaproyectosestudiantes.dao;

import com.ucompensar.sistemaproyectosestudiantes.model.entity.Docente;
import jakarta.persistence.EntityManager;

public class DocenteDAO extends GenericDAO<Docente, Long> {
    public DocenteDAO(EntityManager em) { super(em, Docente.class); }
}