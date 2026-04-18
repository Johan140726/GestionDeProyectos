
package com.ucompensar.sistemaproyectosestudiantes.service;


import com.ucompensar.sistemaproyectosestudiantes.util.JPAUtil;
import com.ucompensar.sistemaproyectosestudiantes.dao.EstudianteDAO;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Estudiante;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EstudianteService {

    public void crear(Estudiante e) {
        // Validaciones
        if (e.getNombre() == null || e.getNombre().isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        if (e.getCorreo() == null || e.getCorreo().isBlank())
            throw new IllegalArgumentException("El correo no puede estar vacío");
        if (e.getProgramaAcademico() == null || e.getProgramaAcademico().isBlank())
            throw new IllegalArgumentException("El programa académico no puede estar vacío");

        EntityManager em = JPAUtil.getEntityManager();
        try { new EstudianteDAO(em).crear(e); } finally { em.close(); }
    }

    public Estudiante buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new EstudianteDAO(em).buscarPorId(id); } finally { em.close(); }
    }

    public List<Estudiante> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new EstudianteDAO(em).listarTodos(); } finally { em.close(); }
    }

    public void actualizar(Estudiante e) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new EstudianteDAO(em).actualizar(e); } finally { em.close(); }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new EstudianteDAO(em).eliminar(id); } finally { em.close(); }
    }
}
