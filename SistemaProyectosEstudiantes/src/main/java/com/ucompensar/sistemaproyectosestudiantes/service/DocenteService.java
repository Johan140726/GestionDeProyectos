
package com.ucompensar.sistemaproyectosestudiantes.service;

import com.ucompensar.sistemaproyectosestudiantes.dao.DocenteDAO;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Docente;
import com.ucompensar.sistemaproyectosestudiantes.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class DocenteService {

    public void crear(Docente d) {
        if (d.getNombre() == null || d.getNombre().isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        if (d.getCorreo() == null || d.getCorreo().isBlank())
            throw new IllegalArgumentException("El correo no puede estar vacío");
        if (d.getArea() == null || d.getArea().isBlank())
            throw new IllegalArgumentException("El área no puede estar vacía");

        EntityManager em = JPAUtil.getEntityManager();
        try { new DocenteDAO(em).crear(d); } finally { em.close(); }
    }

    public Docente buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new DocenteDAO(em).buscarPorId(id); } finally { em.close(); }
    }

    public List<Docente> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new DocenteDAO(em).listarTodos(); } finally { em.close(); }
    }

    public void actualizar(Docente d) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new DocenteDAO(em).actualizar(d); } finally { em.close(); }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new DocenteDAO(em).eliminar(id); } finally { em.close(); }
    }
}