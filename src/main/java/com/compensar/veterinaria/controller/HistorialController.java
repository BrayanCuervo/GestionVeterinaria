package com.compensar.veterinaria.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.compensar.veterinaria.model.entity.HistorialClinico;
import com.compensar.veterinaria.service.HistorialClinicoService;
import com.compensar.veterinaria.util.MapperUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/historial")
public class HistorialController extends HttpServlet {

    private final HistorialClinicoService service = new HistorialClinicoService();
    private final ObjectMapper mapper = MapperUtil.get();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");

        String id = req.getParameter("id");

        if (id != null) {
            HistorialClinico historial = service.buscarPorId(Long.parseLong(id));
            mapper.writeValue(resp.getWriter(), historial);
        } else {
            List<HistorialClinico> lista = service.listarTodos();
            mapper.writeValue(resp.getWriter(), lista);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HistorialClinico historial = mapper.readValue(req.getInputStream(), HistorialClinico.class);
        service.crear(historial);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HistorialClinico historial = mapper.readValue(req.getInputStream(), HistorialClinico.class);
        service.actualizar(historial);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        service.eliminar(Long.parseLong(id));
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}