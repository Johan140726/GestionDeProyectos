
package com.ucompensar.sistemaproyectosestudiantes.controller;


import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ucompensar.sistemaproyectosestudiantes.model.entity.Actividad;
import com.ucompensar.sistemaproyectosestudiantes.service.ActividadService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/actividades")
public class ActividadController extends HttpServlet {

    private final ActividadService service = new ActividadService();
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
            Actividad a = mapper.treeToValue(json, Actividad.class);
            Long idProyecto = json.get("idProyecto").asLong();
            service.crear(a, idProyecto);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("{\"mensaje\":\"Actividad creada exitosamente\"}");
        } catch (IllegalArgumentException ex) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + ex.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        JsonNode json = mapper.readTree(req.getInputStream());
        Actividad a = mapper.treeToValue(json, Actividad.class);
        Long idProyecto = json.has("idProyecto") ? json.get("idProyecto").asLong() : null;
        service.actualizar(a, idProyecto);
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Actividad actualizada\"}");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().write("{\"mensaje\":\"Actividad eliminada\"}");
    }
}