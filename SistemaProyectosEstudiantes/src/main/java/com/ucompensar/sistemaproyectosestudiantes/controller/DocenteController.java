/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Docente;
import com.ucompensar.sistemaproyectosestudiantes.service.DocenteService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/docentes")
public class DocenteController extends HttpServlet {

    private final DocenteService service = new DocenteService();
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String id = req.getParameter("id");
        if (id != null) {
            mapper.writeValue(resp.getWriter(), service.buscarPorId(Long.parseLong(id)));
        } else {
            mapper.writeValue(resp.getWriter(), service.listarTodos());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        try {
            Docente d = mapper.readValue(req.getInputStream(), Docente.class);
            service.crear(d);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("{\"mensaje\":\"Docente creado exitosamente\"}");
        } catch (IllegalArgumentException ex) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + ex.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        Docente d = mapper.readValue(req.getInputStream(), Docente.class);
        service.actualizar(d);
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Docente actualizado\"}");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Docente eliminado\"}");
    }
}