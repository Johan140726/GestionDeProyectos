/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.service;


import com.ucompensar.sistemaproyectosestudiantes.dao.*;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.*;
import com.ucompensar.sistemaproyectosestudiantes.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.Arrays;
import java.util.List;

public class EntregableService {

    private static final List<String> ESTADOS_VALIDOS =
            Arrays.asList("pendiente", "en_progreso", "entregado");

    public void crear(Entregable e, Long idActividad, Long idEstudiante) {
        if (e.getEstado() == null || !ESTADOS_VALIDOS.contains(e.getEstado()))
            throw new IllegalArgumentException("Estado inválido. Use: pendiente, en_progreso, entregado");

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Actividad actividad = new ActividadDAO(em).buscarPorId(idActividad);
            Estudiante estudiante = new EstudianteDAO(em).buscarPorId(idEstudiante);
            if (actividad == null) throw new IllegalArgumentException("Actividad no encontrada");
            if (estudiante == null) throw new IllegalArgumentException("Estudiante no encontrado");
            e.setActividad(actividad);
            e.setEstudiante(estudiante);
            new EntregableDAO(em).crear(e);
        } finally { em.close(); }
    }

    public Entregable buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new EntregableDAO(em).buscarPorId(id); } finally { em.close(); }
    }

    public List<Entregable> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new EntregableDAO(em).listarTodos(); } finally { em.close(); }
    }

    public void actualizar(Entregable e, Long idActividad, Long idEstudiante) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            if (idActividad != null) {
                Actividad a = new ActividadDAO(em).buscarPorId(idActividad);
                e.setActividad(a);
            }
            if (idEstudiante != null) {
                Estudiante est = new EstudianteDAO(em).buscarPorId(idEstudiante);
                e.setEstudiante(est);
            }
            new EntregableDAO(em).actualizar(e);
        } finally { em.close(); }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new EntregableDAO(em).eliminar(id); } finally { em.close(); }
    }
}