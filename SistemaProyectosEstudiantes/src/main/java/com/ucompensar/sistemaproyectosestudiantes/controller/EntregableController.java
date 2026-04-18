/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ucompensar.sistemaproyectosestudiantes.controller;


import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Entregable;
import com.ucompensar.sistemaproyectosestudiantes.service.EntregableService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/entregables")
public class EntregableController extends HttpServlet {

    private final EntregableService service = new EntregableService();
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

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
            JsonNode json = mapper.readTree(req.getInputStream());
            Entregable e = mapper.treeToValue(json, Entregable.class);
            Long idActividad = json.get("idActividad").asLong();
            Long idEstudiante = json.get("idEstudiante").asLong();
            service.crear(e, idActividad, idEstudiante);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("{\"mensaje\":\"Entregable creado exitosamente\"}");
        } catch (IllegalArgumentException ex) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + ex.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        JsonNode json = mapper.readTree(req.getInputStream());
        Entregable e = mapper.treeToValue(json, Entregable.class);
        Long idActividad = json.has("idActividad") ? json.get("idActividad").asLong() : null;
        Long idEstudiante = json.has("idEstudiante") ? json.get("idEstudiante").asLong() : null;
        service.actualizar(e, idActividad, idEstudiante);
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Entregable actualizado\"}");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Entregable eliminado\"}");
    }
}