/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.service;

import com.ucompensar.sistemaproyectosestudiantes.dao.DocenteDAO;
import com.ucompensar.sistemaproyectosestudiantes.dao.ProyectoDAO;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Docente;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Proyecto;
import com.ucompensar.sistemaproyectosestudiantes.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ProyectoService {

    public void crear(Proyecto p, Long idDocente) {
        if (p.getNombre() == null || p.getNombre().isBlank())
            throw new IllegalArgumentException("El nombre del proyecto no puede estar vacío");
        if (p.getFechaInicio() == null)
            throw new IllegalArgumentException("La fecha de inicio es obligatoria");
        if (p.getFechaFin() == null)
            throw new IllegalArgumentException("La fecha de fin es obligatoria");
        if (p.getFechaFin().isBefore(p.getFechaInicio()))
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Docente docente = new DocenteDAO(em).buscarPorId(idDocente);
            if (docente == null) throw new IllegalArgumentException("Docente no encontrado");
            p.setDocente(docente);
            new ProyectoDAO(em).crear(p);
        } finally { em.close(); }
    }

    public Proyecto buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new ProyectoDAO(em).buscarPorId(id); } finally { em.close(); }
    }

    public List<Proyecto> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try { return new ProyectoDAO(em).listarTodos(); } finally { em.close(); }
    }

    public void actualizar(Proyecto p, Long idDocente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            if (idDocente != null) {
                Docente docente = new DocenteDAO(em).buscarPorId(idDocente);
                p.setDocente(docente);
            }
            new ProyectoDAO(em).actualizar(p);
        } finally { em.close(); }
    }

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { new ProyectoDAO(em).eliminar(id); } finally { em.close(); }
    }
}