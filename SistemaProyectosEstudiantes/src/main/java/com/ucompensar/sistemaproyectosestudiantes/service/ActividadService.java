
package com.ucompensar.sistemaproyectosestudiantes.service;

import com.ucompensar.sistemaproyectosestudiantes.dao.ActividadDAO;
import com.ucompensar.sistemaproyectosestudiantes.dao.ProyectoDAO;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Actividad;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Proyecto;
import com.ucompensar.sistemaproyectosestudiantes.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ActividadService {

    public void crear(Actividad a, Long idProyecto) {
        if (a.getNombre() == null || a.getNombre().isBlank())
            throw new IllegalArgumentException("El nombre de la actividad no puede estar vacío");
        if (a.getFechaEntrega() == null)
            throw new IllegalArgumentException("La fecha de entrega es obligatoria");

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Proyecto proyecto = new ProyectoDAO(em).buscarPorId(idProyecto);
            if (proyecto == null) throw new IllegalArgumentException("Proyecto no encontrado");
            a.setProyecto(proyecto);
            new ActividadDAO(em).crear(a);
        } finally { em.close(); }
    }

    public Actividad buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new ActividadDAO(em).buscarPorId(id); } finally { em.close(); }
    }

    public List<Actividad> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new ActividadDAO(em).listarTodos(); } finally { em.close(); }
    }

    public void actualizar(Actividad a, Long idProyecto) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            if (idProyecto != null) {
                Proyecto p = new ProyectoDAO(em).buscarPorId(idProyecto);
                a.setProyecto(p);
            }
            new ActividadDAO(em).actualizar(a);
        } finally { em.close(); }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new ActividadDAO(em).eliminar(id); } finally { em.close(); }
    }
}